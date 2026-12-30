# TP 23 : Migration de Eureka vers Consul

## Étapes de migration
1. Remplacer `spring-cloud-starter-netflix-eureka-client` par `spring-cloud-starter-consul-discovery` et `spring-boot-starter-actuator`.
2. Remplacer `eureka.*` par `spring.cloud.consul.*` (`host: localhost`, `port: 8500`).
3. Démarrer Consul localement : `consul agent -dev` (UI sur `http://localhost:8500/`).
4. Vérifier les services `SERVICE-CLIENT` et `SERVICE-GATEWAY` avec health check `passing`.
