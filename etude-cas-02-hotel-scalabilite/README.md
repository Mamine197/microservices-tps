# Étude de Cas : Analyse Scalabilité/Performance des APIs Modernes (Gestion d'Hôtel)

## Paradigmes comparés
- **REST** (Spring Boot)
- **SOAP** (Spring Boot / JAX-WS)
- **GraphQL** (Apollo Server)
- **gRPC** (Java gRPC + Protobuf)

## Modèle de données (`sql/schema.sql`)
- `Client` (`id`, `nom`, `prenom`, `email`, `telephone`)
- `Chambre` (`id`, `type`, `prix`, `disponible`)
- `Réservation` (`client`, `chambre`, `dateDebut`, `dateFin`, `preferences`)

## Protocole de test
- **Concurrence** : `10`, `100`, `500`, `1000` requêtes simultanées
- **Tailles de payload** : `1 KB` (Small), `10 KB` (Medium), `100 KB` (Large)
- **Outils** : k6, JMeter, Prometheus + Grafana, Jaeger

## Matrice de synthèse
| Critère | REST | SOAP | GraphQL | gRPC |
|---|---|---|---|---|
| Latence & Débit | Bon | Moyen (XML verbeux) | Bon (flexible) | Excellent (HTTP/2 + Protobuf) |
| Taille des messages | Moyenne (JSON) | Élevée (XML) | Optimisée (champs ciblés) | Minimale (binaire) |
| Simplicité d'intégration | Très élevée | Moyenne | Élevée | Moyenne (contrats `.proto`) |
| Cas d'usage idéal | APIs publiques / CRUD | Systèmes d'entreprise legacy | Clients frontends / agrégation | Microservices internes haute performance |
