# account-bank

Kata « compte bancaire » : dépôt, retrait et historique des opérations, avec un backend Spring Boot et un front Angular.

## Structure (après fusion)
```
account-bank/
├── backend/    # ex-AccountBank : API REST Spring Boot
├── core/       # ex-GenaralBank : domaine pur, archi hexagonale + TDD
└── frontend/   # ex-AccountBankUI : Angular
```

## Stack
- **core** : Java 17 · JUnit 4 · architecture hexagonale (ports/adapters) · TDD
- **backend** : Java 8 · Spring Boot 2.1 · Spring Data JPA · H2 · Lombok · Swagger (springfox)
- **frontend** : Angular 8 · TypeScript

## User stories
1. Déposer de l'argent sur son compte.
2. Retirer tout ou partie de son épargne.
3. Consulter l'historique (opération, date, montant, solde).

## API (backend)
| Méthode | Route |
|---|---|
| POST | `/api/client` · `/api/account` |
| POST | `/api/operation/deposit` · `/api/operation/withdrawal` |
| GET | `/api/history/{clientId}/{accountId}` |

## Lancement
```bash
cd backend && mvn spring-boot:run      # JDK 8 ou 11 · http://localhost:8080 · Swagger : /swagger-ui.html
cd frontend && npm install && npm start  # http://localhost:4200
cd core && mvn test
```

## Statut
🟡 Fonctionnel mais stack datée. Prochaine étape : brancher `backend` sur le domaine `core` et passer en Java 21 / Spring Boot 3 / Angular récent.

## Licence
MIT
