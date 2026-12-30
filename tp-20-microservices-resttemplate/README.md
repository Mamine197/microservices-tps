# TP 20 : Architecture Micro-services avec RestTemplate

- `client-service` (`8081`, MySQL `clientservicedb`) -> `/api/client`
- `car-service` (`8082`, MySQL `carservicedb`, `RestTemplate` vers Gateway `http://localhost:8888/SERVICE-CLIENT/api/client/`) -> `/api/car`
- Utilise Eureka Server (`8761`) et Gateway (`8888`) comme dans le TP 19.
