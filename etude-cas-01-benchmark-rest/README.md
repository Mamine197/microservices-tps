# Étude de cas – Benchmark de performances des Web Services REST

## Variantes comparées
1. **Variante A** : Jersey (JAX-RS) + Hibernate (contrôleurs manuels)
2. **Variante C** : Spring Boot + `@RestController` + Spring Data JPA (`JOIN FETCH` anti-N+1)
3. **Variante D** : Spring Boot + Spring Data REST (exposition HAL automatique + projections)

## Jeu de données & Scénarios JMeter
- **Dataset** : `2 000` catégories et `100 000` items (`sql/schema.sql`)
- **READ-heavy** : 50% `GET /items`, 20% `GET /items?categoryId=`, 20% `GET /categories/{id}/items`, 10% `GET /categories` (`50→100→200` threads)
- **JOIN-filter** : 70% `GET /items?categoryId=`, 30% `GET /items/{id}` (`60→120` threads)
- **MIXED** : 40% `GET /items`, 20% `POST /items`, 10% `PUT /items/{id}`, 10% `DELETE /items/{id}`, 10% `POST /categories`, 10% `PUT /categories/{id}`
- **HEAVY-body** : 50% `POST /items` (5 KB), 50% `PUT /items/{id}` (5 KB)

## Synthèse comparative
| Critère | Variante A (Jersey) | Variante C (`@RestController`) | Variante D (Spring Data REST) |
|---|---|---|---|
| Contrôle du payload | Total (DTO/Jackson) | Total (DTO/Jackson) | Moyen (HAL + Projections) |
| Risque N+1 | Maîtrisé via `JOIN FETCH` | Maîtrisé via `JOIN FETCH` | À surveiller sur les liens HAL |
| Productivité CRUD | Moyenne | Bonne | Très élevée |
| Recommandation | APIs haute performance sur mesure | Standard microservices Spring | Prototypage rapide & APIs orientées données |
