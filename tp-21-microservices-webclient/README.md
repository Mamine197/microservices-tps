# TP 21 : Architecture Micro-services avec WebClient

- `service-car` (`8082`) utilise `WebClient.Builder` annoté `@LoadBalanced` pour appeler `http://SERVICE-CLIENT/api/clients/{id}` via Spring Cloud LoadBalancer + Eureka.
- Endpoints : `POST /api/cars`, `GET /api/cars`, `GET /api/cars/byClient/{clientId}`.
