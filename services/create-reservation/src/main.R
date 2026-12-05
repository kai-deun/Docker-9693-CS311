required_packages <- c("DBI", "RPostgres", "grpc")
missing_packages <- required_packages[
  !vapply(required_packages, requireNamespace, logical(1), quietly = TRUE)
]
if (length(missing_packages) > 0L) {
  stop(
    paste("Missing required R packages:", paste(missing_packages, collapse = ", ")),
    call. = FALSE
  )
}

database_url <- Sys.getenv("DATABASE_URL")
if (!nzchar(database_url)) {
  stop("DATABASE_URL must be set.", call. = FALSE)
}

parse_database_url <- function(value) {
  pattern <- paste0(
    "^postgres(?:ql)?://([^:/@]+):([^@/]*)@([^:/?#]+)",
    "(?::([0-9]+))?/([^?/#]+)(?:\\?.*)?$"
  )
  match <- regmatches(value, regexec(pattern, value, perl = TRUE))[[1]]
  if (length(match) != 6L) {
    stop("DATABASE_URL must be a PostgreSQL connection URL.", call. = FALSE)
  }

  list(
    user = utils::URLdecode(match[2]),
    password = utils::URLdecode(match[3]),
    host = match[4],
    port = if (nzchar(match[5])) as.integer(match[5]) else 5432L,
    dbname = utils::URLdecode(match[6])
  )
}

database_options <- parse_database_url(database_url)

connect_database <- function() {
  do.call(
    DBI::dbConnect,
    c(list(drv = RPostgres::Postgres()), database_options)
  )
}

with_database <- function(action) {
  connection <- connect_database()
  on.exit(DBI::dbDisconnect(connection), add = TRUE)
  action(connection)
}

with_database(function(connection) {
  DBI::dbExecute(
    connection,
    paste(
      "CREATE TABLE IF NOT EXISTS reservations (",
      "id TEXT PRIMARY KEY DEFAULT ('r_' || gen_random_uuid()::text),",
      "name TEXT NOT NULL CHECK (length(btrim(name)) > 0),",
      "reservation_date DATE NOT NULL,",
      "created_at TIMESTAMPTZ NOT NULL DEFAULT now()",
      ")"
    )
  )
})

parse_reservation_date <- function(value) {
  if (!is.character(value) || length(value) != 1L || is.na(value)) {
    stop("date must use MM/DD/YYYY format.", call. = FALSE)
  }

  if (!grepl("^[0-9]{2}/[0-9]{2}/[0-9]{4}$", value)) {
    stop("date must use MM/DD/YYYY format.", call. = FALSE)
  }

  parsed <- suppressWarnings(as.Date(value, format = "%m/%d/%Y"))
  if (is.na(parsed) || format(parsed, "%m/%d/%Y") != value) {
    stop("date must be a valid calendar date in MM/DD/YYYY format.", call. = FALSE)
  }
  if (parsed < Sys.Date()) {
    stop("date cannot be in the past.", call. = FALSE)
  }

  parsed
}

create_reservation <- function(request) {
  name <- trimws(as.character(request$name))
  if (length(name) != 1L || is.na(name) || !nzchar(name)) {
    stop("name is required.", call. = FALSE)
  }

  reservation_date <- parse_reservation_date(as.character(request$date))

  id <- with_database(function(connection) {
    result <- DBI::dbGetQuery(
      connection,
      paste(
        "INSERT INTO reservations (name, reservation_date)",
        "VALUES ($1, $2)",
        "RETURNING id"
      ),
      params = list(name, reservation_date)
    )
    result$id[[1]]
  })

  grpc::newResponse(
    id = id,
    name = name,
    date = format(reservation_date, "%m/%d/%Y")
  )
}

proto_path <- Sys.getenv("PROTO_PATH", unset = "proto/reservation.proto")
if (!file.exists(proto_path)) {
  stop(sprintf("Protobuf definition not found: %s", proto_path), call. = FALSE)
}

services <- grpc::read_services(proto_path)
create_service <- services["CreateReservation"]
if (length(create_service) != 1L || is.null(create_service[[1]])) {
  stop("CreateReservation RPC is missing from the protobuf definition.", call. = FALSE)
}
create_service$CreateReservation$f <- create_reservation

port <- Sys.getenv("GRPC_PORT", unset = "50051")
if (!grepl("^[0-9]+$", port) || as.integer(port) < 1L || as.integer(port) > 65535L) {
  stop("GRPC_PORT must be a valid TCP port.", call. = FALSE)
}

grpc::start_server(create_service, paste0("0.0.0.0:", port))
