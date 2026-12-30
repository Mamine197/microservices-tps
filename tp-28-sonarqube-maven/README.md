# TP 28 : SonarQube (local) — Analyse d'un projet Java Maven, lecture Quality Gate et issues

## Commandes
```bash
docker compose up -d
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=microservices-java-maven \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.token=YOUR_SONAR_TOKEN
```
- Interface SonarQube : `http://localhost:9000` (identifiants par défaut `admin` / `admin`)
