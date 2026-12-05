package reservation;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.Status;
import io.grpc.protobuf.services.ProtoReflectionService;
import io.grpc.stub.StreamObserver;
import reservation.ReservationOuterClass.DeleteSyncRequest;
import reservation.ReservationOuterClass.DeleteSyncResponse;
import reservation.ReservationOuterClass.ListReservationsRequest;
import reservation.ReservationOuterClass.ListReservationsResponse;
import reservation.ReservationOuterClass.ReadReservationRequest;
import reservation.ReservationOuterClass.Reservation;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.concurrent.TimeUnit;

public class ReadReservationService {

    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(env("GRPC_PORT", "50051"));
        String dbUrl = env("DATABASE_URL",
            "postgres://read_user:read_dev_password@localhost:5432/read_reservations");

        Db db = new Db(dbUrl);
        db.waitUntilReady(30);
        db.runScript("/schema.sql");
        if ("true".equalsIgnoreCase(env("SEED_DATA", "false"))) {
            db.runScript("/seed.sql");
        }

        Server server = ServerBuilder.forPort(port)
            .addService(new ReadImpl(db))
            .addService(ProtoReflectionService.newInstance())
            .build()
            .start();
        System.out.println("read-reservation gRPC server listening on :" + port);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            server.shutdown();
            try { server.awaitTermination(5, TimeUnit.SECONDS); } catch (InterruptedException ignored) { }
        }));
        server.awaitTermination();
    }

    private static String env(String k, String def) {
        String v = System.getenv(k);
        return (v == null || v.isBlank()) ? def : v;
    }

    static class Db {
        private final String jdbcUrl, user, pass;

        Db(String databaseUrl) {
            URI u = URI.create(databaseUrl);
            String[] ui = u.getUserInfo() == null ? new String[]{"", ""} : u.getUserInfo().split(":", 2);
            this.user = ui[0];
            this.pass = ui.length > 1 ? ui[1] : "";
            int p = u.getPort() == -1 ? 5432 : u.getPort();
            this.jdbcUrl = "jdbc:postgresql://" + u.getHost() + ":" + p + u.getPath();
        }

        Connection conn() throws SQLException {
            return DriverManager.getConnection(jdbcUrl, user, pass);
        }

        void waitUntilReady(int attempts) throws InterruptedException {
            for (int i = 1; i <= attempts; i++) {
                try (Connection c = conn()) { return; }
                catch (SQLException e) {
                    System.out.println("Waiting for database (" + i + "/" + attempts + "): " + e.getMessage());
                    Thread.sleep(2000);
                }
            }
            throw new IllegalStateException("Database not reachable");
        }

        void runScript(String resource) throws IOException, SQLException {
            String sql;
            try (InputStream in = ReadReservationService.class.getResourceAsStream(resource)) {
                if (in == null) throw new IOException("Missing resource " + resource);
                sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
            try (Connection c = conn(); Statement st = c.createStatement()) {
                for (String stmt : sql.split(";\\s*\\n")) {
                    if (!stmt.isBlank()) st.execute(stmt);
                }
            }
        }
    }

    static class ReadImpl extends ReadReservationServiceGrpc.ReadReservationServiceImplBase {
        private final Db db;
        ReadImpl(Db db) { this.db = db; }

        @Override
        public void readReservation(ReadReservationRequest req, StreamObserver<Reservation> out) {
            String id = req.getReservationId();
            if (id == null || id.isBlank()) {
                out.onError(Status.INVALID_ARGUMENT.withDescription("reservation_id is required").asRuntimeException());
                return;
            }
            try (Connection c = db.conn();
                 PreparedStatement ps = c.prepareStatement(
                     "SELECT id, guest_name, to_char(check_in, 'MM/DD/YYYY') AS date, room_number, to_char(check_out, 'MM/DD/YYYY') AS end_date, num_guests FROM reservations WHERE id = ?")) {
                ps.setString(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        out.onError(Status.NOT_FOUND
                            .withDescription("Reservation " + id + " not found").asRuntimeException());
                        return;
                    }
                    out.onNext(Reservation.newBuilder()
                        .setId(rs.getString("id"))
                        .setName(rs.getString("guest_name"))
                        .setDate(rs.getString("date"))
                        .setSuiteId(parseSuiteId(rs.getString("room_number")))
                        .setEndDate(rs.getString("end_date"))
                        .setGuests(rs.getInt("num_guests"))
                        .build());
                    out.onCompleted();
                }
            } catch (SQLException e) {
                out.onError(Status.INTERNAL.withDescription("Database error: " + e.getMessage()).asRuntimeException());
            }
        }

        @Override
        public void listReservations(ListReservationsRequest req, StreamObserver<ListReservationsResponse> out) {
            ListReservationsResponse.Builder resp = ListReservationsResponse.newBuilder();
            try (Connection c = db.conn();
                 PreparedStatement ps = c.prepareStatement(
                     "SELECT id, guest_name, to_char(check_in, 'MM/DD/YYYY') AS date, room_number, to_char(check_out, 'MM/DD/YYYY') AS end_date, num_guests FROM reservations ORDER BY check_in ASC");
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resp.addReservations(Reservation.newBuilder()
                        .setId(rs.getString("id"))
                        .setName(rs.getString("guest_name"))
                        .setDate(rs.getString("date"))
                        .setSuiteId(parseSuiteId(rs.getString("room_number")))
                        .setEndDate(rs.getString("end_date"))
                        .setGuests(rs.getInt("num_guests"))
                        .build());
                }
                out.onNext(resp.build());
                out.onCompleted();
            } catch (SQLException e) {
                out.onError(Status.INTERNAL.withDescription("Database error: " + e.getMessage()).asRuntimeException());
            }
        }

        @Override
        public void syncReservation(Reservation req, StreamObserver<Reservation> out) {
            if (req.getId().isBlank() || req.getName().isBlank()) {
                out.onError(Status.INVALID_ARGUMENT.withDescription("id and name are required").asRuntimeException());
                return;
            }
            java.sql.Date checkIn, checkOut;
            try {
                checkIn = parseSqlDate(req.getDate());
                checkOut = req.getEndDate().isBlank() ? checkIn : parseSqlDate(req.getEndDate());
            } catch (IllegalArgumentException e) {
                out.onError(Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asRuntimeException());
                return;
            }
            String sql = "INSERT INTO reservations (id, guest_name, guest_email, room_type, room_number, check_in, check_out, num_guests, status, total_price) "
                + "VALUES (?, ?, '', 'Suite', ?, ?, ?, ?, 'CONFIRMED', 0) "
                + "ON CONFLICT (id) DO UPDATE SET guest_name = EXCLUDED.guest_name, check_in = EXCLUDED.check_in, check_out = EXCLUDED.check_out, room_number = EXCLUDED.room_number, num_guests = EXCLUDED.num_guests";
            try (Connection c = db.conn(); PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, req.getId());
                ps.setString(2, req.getName());
                ps.setString(3, String.valueOf(req.getSuiteId() > 0 ? req.getSuiteId() : 1));
                ps.setDate(4, checkIn);
                ps.setDate(5, checkOut);
                ps.setInt(6, req.getGuests() > 0 ? req.getGuests() : 1);
                ps.executeUpdate();
                out.onNext(req);
                out.onCompleted();
            } catch (SQLException e) {
                out.onError(Status.INTERNAL.withDescription("Database error: " + e.getMessage()).asRuntimeException());
            }
        }

        @Override
        public void deleteSync(DeleteSyncRequest req, StreamObserver<DeleteSyncResponse> out) {
            if (req.getReservationId().isBlank()) {
                out.onError(Status.INVALID_ARGUMENT.withDescription("reservation_id is required").asRuntimeException());
                return;
            }
            try (Connection c = db.conn();
                 PreparedStatement ps = c.prepareStatement("DELETE FROM reservations WHERE id = ?")) {
                ps.setString(1, req.getReservationId());
                int rows = ps.executeUpdate();
                out.onNext(DeleteSyncResponse.newBuilder().setDeleted(rows > 0).build());
                out.onCompleted();
            } catch (SQLException e) {
                out.onError(Status.INTERNAL.withDescription("Database error: " + e.getMessage()).asRuntimeException());
            }
        }

        private static int parseSuiteId(String raw) {
            try {
                int suiteId = Integer.parseInt(raw);
                return suiteId >= 1 && suiteId <= 6 ? suiteId : 1;
            } catch (NumberFormatException e) {
                return 1;
            }
        }

        private static java.sql.Date parseSqlDate(String raw) {
            try {
                java.time.format.DateTimeFormatter format = java.time.format.DateTimeFormatter
                    .ofPattern("MM/dd/uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT);
                return java.sql.Date.valueOf(java.time.LocalDate.parse(raw, format));
            } catch (java.time.DateTimeException | NullPointerException e) {
                throw new IllegalArgumentException("date must be a valid calendar date in MM/DD/YYYY format.");
            }
        }
    }
}
