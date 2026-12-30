# TP 19 : Orchestration de microservices avec Spring Cloud (Eureka, Gateway, OpenFeign)

- `eureka-server` (`8761`)
- `service-client` (`8088`, `SERVICE-CLIENT`)
- `service-voiture` (`8089`, `SERVICE-VOITURE`, `@FeignClient("SERVICE-CLIENT")`)
- `gateway` (`8888`, routage statique/dynamique `lb://SERVICE-CLIENT` et `lb://SERVICE-VOITURE`)
