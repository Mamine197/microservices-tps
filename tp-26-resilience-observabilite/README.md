# TP 26 : Microservice observable & résilient (MySQL + Actuator + Profiles + Wait Strategy + Resilience4j + Multi-instances)

- Wait Strategy Docker Compose via `healthcheck` MySQL + `condition: service_healthy`
- Multi-instances : `app-1` (`8081`) et `app-2` (`8082`)
- Actuator + Prometheus : `/actuator/health`, `/actuator/metrics`, `/actuator/prometheus`, `/actuator/circuitbreakers`
- Resilience4j : `@CircuitBreaker` + `@Retry` sur `GET /api/quote?fail=true|false`
