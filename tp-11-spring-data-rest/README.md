# TP 11 : Spring Data REST

## Endpoints exposés (`/api`)
- `GET /api/comptes`
- `GET /api/comptes?page=0&size=2&sort=solde,desc`
- `GET /api/comptes/1?projection=solde`
- `GET /api/comptes/1?projection=mobile`
- `GET /api/comptes/search/byType?t=EPARGNE`
- `GET /api/clients/1/comptes`
- `GET /api/comptes/1/client?projection=clientDetails`
