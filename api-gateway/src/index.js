const http = require('node:http');
const path = require('node:path');
const grpc = require('@grpc/grpc-js');
const protoLoader = require('@grpc/proto-loader');

const protoDir = path.join(__dirname, '..', '..', 'proto');
const reservation = grpc.loadPackageDefinition(
  protoLoader.loadSync(
    ['reservation.proto', 'delete_reservation.proto'].map((file) => path.join(protoDir, file)),
    { keepCase: true, defaults: true },
  ),
).reservation;

const client = (service, addressVar) =>
  new reservation[service](process.env[addressVar], grpc.credentials.createInsecure());

const services = {
  create: client('CreateReservationService', 'CREATE_SERVICE_ADDRESS'),
  read: client('ReadReservationService', 'READ_SERVICE_ADDRESS'),
  update: client('UpdateReservationService', 'UPDATE_SERVICE_ADDRESS'),
  delete: client('DeleteReservationService', 'DELETE_SERVICE_ADDRESS'),
};

const grpcToHttp = {
  [grpc.status.INVALID_ARGUMENT]: 400,
  [grpc.status.NOT_FOUND]: 404,
  [grpc.status.ALREADY_EXISTS]: 409,
  [grpc.status.FAILED_PRECONDITION]: 409,
  [grpc.status.UNIMPLEMENTED]: 501,
  [grpc.status.UNAVAILABLE]: 503,
  [grpc.status.DEADLINE_EXCEEDED]: 504,
};

const MAX_BODY_BYTES = 1_000_000;

const httpError = (status, message) => Object.assign(new Error(message), { status });

const call = (service, method, request) =>
  new Promise((resolve, reject) => {
    service[method](request, { deadline: Date.now() + 5000 }, (err, response) =>
      err ? reject(err) : resolve(response),
    );
  });

async function readJson(req) {
  const chunks = [];
  let size = 0;
  // Keep draining past the limit so the 413 response can still be sent on this connection.
  for await (const chunk of req) {
    size += chunk.length;
    if (size <= MAX_BODY_BYTES) chunks.push(chunk);
  }
  if (size > MAX_BODY_BYTES) throw httpError(413, 'Request body is too large.');

  let body;
  try {
    body = JSON.parse(Buffer.concat(chunks).toString('utf8'));
  } catch {
    throw httpError(400, 'Request body must be valid JSON.');
  }
  if (body === null || typeof body !== 'object' || Array.isArray(body)) {
    throw httpError(400, 'Request body must be a JSON object.');
  }
  return body;
}

function validateCreateReservation(body) {
  const name = typeof body.name === 'string' ? body.name.trim() : '';
  if (!name) throw httpError(400, 'name is required.');

  const date = body.date;
  const match = typeof date === 'string' && date.match(/^(\d{2})\/(\d{2})\/(\d{4})$/);
  if (!match) throw httpError(400, 'date must use MM/DD/YYYY format.');

  const month = Number(match[1]);
  const day = Number(match[2]);
  const year = Number(match[3]);
  const leapYear = year % 4 === 0 && (year % 100 !== 0 || year % 400 === 0);
  const daysInMonth = [31, leapYear ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31];
  if (month < 1 || month > 12 || day < 1 || day > daysInMonth[month - 1]) {
    throw httpError(400, 'date must be a valid calendar date in MM/DD/YYYY format.');
  }

  const dateKey = year * 10_000 + month * 100 + day;
  const today = new Date();
  const todayKey =
    today.getUTCFullYear() * 10_000 + (today.getUTCMonth() + 1) * 100 + today.getUTCDate();
  if (dateKey < todayKey) throw httpError(400, 'date cannot be in the past.');

  return { name, date };
}

async function route(req) {
  const match = new URL(req.url, 'http://gateway').pathname.match(/^\/reservations(?:\/([^/]+))?\/?$/);
  if (!match) throw httpError(404, 'Not found.');

  let id;
  try {
    id = match[1] && decodeURIComponent(match[1]);
  } catch {
    throw httpError(400, 'Reservation ID is not valid URL encoding.');
  }

  if (!id && req.method === 'GET') {
    const result = await call(services.read, 'ListReservations', {});
    return [200, result.reservations || []];
  }
  if (!id && req.method === 'POST') {
    const body = await readJson(req);
    const request = validateCreateReservation(body);
    if (body.end_date !== undefined) {
      validateCreateReservation({ name: request.name, date: body.end_date });
    }
    const created = { ...await call(services.create, 'CreateReservation', request), suite_id: body.suite_id || 1, end_date: body.end_date || request.date, guests: body.guests || 1 };
    await Promise.all([
      call(services.read, 'SyncReservation', created).catch((err) => console.error('Read sync failed:', err.message)),
      call(services.delete, 'RegisterReservation', created).catch((err) => console.error('Delete register failed:', err.message)),
    ]);
    return [201, created];
  }
  if (id && req.method === 'GET') {
    return [200, await call(services.read, 'ReadReservation', { reservation_id: id })];
  }
  if (id && req.method === 'PUT') {
    const body = await readJson(req);
    const request = validateCreateReservation(body);
    if (body.end_date !== undefined) {
      validateCreateReservation({ name: request.name, date: body.end_date });
    }
    const updated = { ...await call(services.update, 'UpdateReservation', { ...body, ...request, id }), suite_id: body.suite_id || 1, end_date: body.end_date || body.date, guests: body.guests || 1 };
    await Promise.all([
      call(services.read, 'SyncReservation', updated).catch((err) => console.error('Read sync failed:', err.message)),
      call(services.delete, 'RegisterReservation', updated).catch((err) => console.error('Delete sync failed:', err.message)),
    ]);
    return [200, updated];
  }
  if (id && req.method === 'DELETE') {
    await call(services.delete, 'DeleteReservation', { reservation_id: id });
    await call(services.read, 'DeleteSync', { reservation_id: id }).catch((err) => console.error('Read delete sync failed:', err.message));
    return [204];
  }
  throw httpError(405, 'Method not allowed.');
}

const server = http.createServer(async (req, res) => {
  // The frontend is served from another port, so browsers need CORS to call the gateway.
  res.setHeader('Access-Control-Allow-Origin', '*');
  if (req.method === 'OPTIONS') {
    res.writeHead(204, {
      'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE',
      'Access-Control-Allow-Headers': 'Content-Type',
    });
    return res.end();
  }

  let status;
  let body;
  try {
    [status, body] = await route(req);
  } catch (err) {
    status = err.status ?? grpcToHttp[err.code] ?? 500;
    // gRPC 4xx details are written for callers; 5xx details can expose internals, so log them instead.
    body = { error: status < 500 ? err.details ?? err.message : 'The reservation service failed.' };
    if (status >= 500) console.error(`${req.method} ${req.url}:`, err.message);
  }

  if (body === undefined) {
    res.writeHead(status);
    return res.end();
  }
  res.writeHead(status, { 'Content-Type': 'application/json' });
  res.end(JSON.stringify(body));
});

server.listen(process.env.PORT ?? 8080, () => {
  console.log(`API Gateway listening on port ${server.address().port}.`);
});

module.exports = server;
