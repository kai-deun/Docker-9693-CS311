const path = require('path');
const grpc = require('@grpc/grpc-js');
const protoLoader = require('@grpc/proto-loader');
const { Pool } = require('pg');

const PROTO_PATH = process.env.PROTO_PATH || path.join(__dirname, '..', 'proto', 'reservation.proto');
const GRPC_PORT = process.env.GRPC_PORT || '50051';
const DATABASE_URL =
  process.env.DATABASE_URL ||
  'postgres://update_user:update_dev_password@update-db:5432/update_reservations';

const pool = new Pool({ connectionString: DATABASE_URL });

async function initDb() {
  await pool.query(`
    CREATE TABLE IF NOT EXISTS reservations (
      id TEXT PRIMARY KEY,
      name TEXT NOT NULL,
      date TEXT NOT NULL,
      room TEXT NOT NULL DEFAULT '',
      start_date TEXT NOT NULL DEFAULT '',
      end_date TEXT NOT NULL DEFAULT '',
      guests INTEGER NOT NULL DEFAULT 1,
      updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
    );
  `);
}

function parseReservationMetadata(dateStr = '') {
  // Supports both plain dates (YYYY-MM-DD) and structured strings if passed
  const parts = String(dateStr).split('|');
  if (parts.length >= 4) {
    return {
      room: parts[0].trim(),
      startDate: parts[1].trim(),
      endDate: parts[2].trim(),
      guests: Number.parseInt(parts[3], 10) || 1,
    };
  }
  return {
    room: '',
    startDate: String(dateStr).trim(),
    endDate: String(dateStr).trim(),
    guests: 1,
  };
}

async function updateReservation(call, callback) {
  try {
    const id = String(call.request.id || '').trim();
    const name = String(call.request.name || '').trim();
    const date = String(call.request.date || '').trim();

    if (!id) {
      return callback({
        code: grpc.status.INVALID_ARGUMENT,
        message: 'Reservation id is required.',
      });
    }
    if (!name) {
      return callback({
        code: grpc.status.INVALID_ARGUMENT,
        message: 'Guest name is required.',
      });
    }
    if (!date) {
      return callback({
        code: grpc.status.INVALID_ARGUMENT,
        message: 'Reservation date is required.',
      });
    }

    const meta = parseReservationMetadata(date);

    const result = await pool.query(
      `INSERT INTO reservations (id, name, date, room, start_date, end_date, guests, updated_at)
       VALUES ($1, $2, $3, $4, $5, $6, $7, NOW())
       ON CONFLICT (id) DO UPDATE SET
         name = EXCLUDED.name,
         date = EXCLUDED.date,
         room = EXCLUDED.room,
         start_date = EXCLUDED.start_date,
         end_date = EXCLUDED.end_date,
         guests = EXCLUDED.guests,
         updated_at = NOW()
       RETURNING id, name, date`,
      [id, name, date, meta.room, meta.startDate, meta.endDate, meta.guests]
    );

    callback(null, result.rows[0]);
  } catch (err) {
    console.error('UpdateReservation failed:', err);
    callback({
      code: grpc.status.INTERNAL,
      message: 'Failed to update reservation.',
    });
  }
}

async function main() {
  await initDb();

  const packageDef = protoLoader.loadSync(PROTO_PATH, {
    keepCase: true,
    longs: String,
    enums: String,
    defaults: true,
    oneofs: true,
  });
  const proto = grpc.loadPackageDefinition(packageDef).reservation;

  const server = new grpc.Server();
  server.addService(proto.UpdateReservationService.service, {
    UpdateReservation: updateReservation,
  });

  server.bindAsync(
    `0.0.0.0:${GRPC_PORT}`,
    grpc.ServerCredentials.createInsecure(),
    (err, port) => {
      if (err) {
        console.error('Failed to bind gRPC server:', err);
        process.exit(1);
      }
      console.log(`UpdateReservationService listening on 0.0.0.0:${port}`);
    }
  );
}

main().catch((err) => {
  console.error('Startup error:', err);
  process.exit(1);
});
