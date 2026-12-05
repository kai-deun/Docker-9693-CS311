FROM rocker/r-ver:4.2.3

WORKDIR /app

RUN apt-get update && apt-get install -y --no-install-recommends \
    build-essential \
    libgrpc-dev \
    libgrpc++-dev \
    libprotobuf-dev \
    libpq-dev \
    pkg-config \
    protobuf-compiler \
  && rm -rf /var/lib/apt/lists/*

RUN R -q -e "install.packages(c('DBI', 'RPostgres', 'remotes'), repos='https://cloud.r-project.org'); remotes::install_github('nfultz/grpc', upgrade='never')"
RUN R -q -e "stopifnot(requireNamespace('grpc', quietly = TRUE))"

COPY proto/reservation.proto ./proto/reservation.proto
COPY services/create-reservation/src/main.R ./main.R

ENV PROTO_PATH=/app/proto/reservation.proto
EXPOSE 50051
CMD ["Rscript", "/app/main.R"]
