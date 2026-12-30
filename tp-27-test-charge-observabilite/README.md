# TP 27 : Test de charge & Observabilité (Concurrence + Verrou DB + Resilience4j + Actuator Metrics)

- Gestion de la concurrence par verrou pessimiste (`@Lock(LockModeType.PESSIMISTIC_WRITE)`) et optimiste (`@Version`)
- Limitation de débit via Resilience4j `@RateLimiter(name = "stockApi")`
- Métriques exposées via Spring Boot Actuator + Micrometer (`/actuator/metrics`, `/actuator/prometheus`)
