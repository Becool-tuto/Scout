# Scout

## Requirements

- Java 25
- Maven Wrapper (`mvnw.cmd` on Windows, `./mvnw` on Unix-like systems)
- PostgreSQL for a non-test application run

Build and run tests:

```shell
./mvnw clean test
```

On Windows, run `mvnw.cmd clean test`.

The application preserves its existing PostgreSQL defaults. Override them for a
local or container deployment with `SPRING_DATASOURCE_URL`,
`SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`.

Build and run the container image. The Dockerfile builds the WAR with Maven and
Java 25 in a builder stage, then runs it on the Java 25 JRE:

```shell
docker build -t scout .
docker run --rm -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/Scout \
  -e SPRING_DATASOURCE_USERNAME=postgres \
  -e SPRING_DATASOURCE_PASSWORD=your-password \
  scout
```

The image runs as a non-root user and uses the Java 25 JRE. Supply database
credentials through environment variables rather than embedding them in the
image.
