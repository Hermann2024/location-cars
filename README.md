# LocAuto

Plateforme de location de voitures electriques avec frontend React et backend Spring Boot en microservices.

## Architecture

- `frontend/`: application React + Vite
- `backend/auth-service`: authentification JWT + utilisateurs persistants
- `backend/catalog-service`: catalogue vehicules persistant
- `backend/booking-service`: reservations persistantes
- `backend/gateway-service`: BFF/API Gateway avec OpenFeign et validation JWT
- `backend/service-registry`: serveur Eureka
- `docker-compose.yml`: orchestration complete avec 3 bases PostgreSQL

## Ports

- `gateway-service`: `8080`
- `auth-service`: `8081`
- `catalog-service`: `8082`
- `booking-service`: `8083`
- `frontend`: `5173`

## Prerequis

- Java 17+
- Maven 3.9+
- Node.js 20+
- Docker Desktop optionnel pour le lancement complet

## Lancement recommande

Depuis la racine:

```bash
docker compose up --build
```

Applications:

- Frontend: `http://localhost:5173`
- Gateway API: `http://localhost:8080`
- Eureka: `http://localhost:8761`

## Lancer le backend

Ouvrir 4 terminaux dans `backend/`:

```bash
mvn -pl auth-service spring-boot:run
mvn -pl catalog-service spring-boot:run
mvn -pl booking-service spring-boot:run
mvn -pl gateway-service spring-boot:run
```

## Lancer le frontend

Dans `frontend/`:

```bash
npm install
npm run dev
```

## Securite demo

- utilisateur: `lea@locauto.fr`
- mot de passe: `demo123`
- le login retourne un JWT
- `GET /api/app/bookings` et `POST /api/app/bookings` exigent `Authorization: Bearer <token>`

## Parcours demo

1. Ouvrir `http://localhost:5173`
2. Cliquer sur `Ouvrir mon espace`
3. Filtrer le catalogue
4. Choisir un vehicule et creer une reservation
5. Voir les reservations rechargees depuis PostgreSQL via le gateway

## Endpoints principaux

- `POST /api/app/auth/login`
- `GET /api/app/home`
- `GET /api/app/vehicles`
- `GET /api/app/vehicles/{code}`
- `GET /api/app/bookings?email=...`
- `POST /api/app/bookings`
