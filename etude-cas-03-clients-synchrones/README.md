# Étude de cas : Clients Synchrones (RestTemplate vs Feign vs WebClient) avec Eureka et Consul

## Endpoints comparés (`service-client` : `8081` -> `SERVICE-VOITURE` : `8082`)
- `GET /api/clients/{id}/car/rest` (`@LoadBalanced RestTemplate`)
- `GET /api/clients/{id}/car/feign` (`@FeignClient("SERVICE-VOITURE")`)
- `GET /api/clients/{id}/car/webclient` (`@LoadBalanced WebClient.Builder` avec `.block()`)

## Synthèse comparative
| Critère | RestTemplate | OpenFeign | WebClient (mode `.block()`) |
|---|---|---|---|
| Simplicité de code | Moyenne | Excellente (déclaratif) | Bonne (fluent API) |
| Empreinte mémoire | Faible | Moyenne (proxies Feign) | Moyenne (Netty + WebFlux) |
| Résilience en panne | Exceptions directes | Intégration facile Resilience4j | Gestion fine `.onErrorResume()` |
| Statut Spring | Maintenance mode | Standard déclaratif Spring Cloud | Recommandé (réactif & moderne) |
