# Database

PostgreSQL in Docker, connected to the app. Set up 18 Nov 2026.

## Why it was needed
- Data JPA + PostgreSQL driver → the app needs a database to start
- No database address, no database running → startup failed
- The database is a **separate program**, reached over the network (port 5432)

## The idea (4 moves)
1. `docker-compose.yaml`: describe the database box
2. `.env`: the password, only on your laptop
3. `docker compose up -d`: start the box
4. `application.yaml`: tell the app the address + password

## Commands (in `KS-PROJECT`, Docker Desktop open)
- First time only: `Copy-Item .env.example .env` (Mac/Linux: `cp .env.example .env`), then set your own `DB_PASSWORD`
- Start: `docker compose up -d`
- Running? `docker ps` · ready? `docker compose logs --tail 5 postgres` → "ready to accept connections"
- Stop (data kept): `docker compose stop` · start again: `docker compose up -d`
- Reset (**deletes all data**): `docker compose down -v`
- Then the app: `cd mycitygov` → `.\mvnw.cmd spring-boot:run` (Mac/Linux: `./mvnw spring-boot:run`) →
  http://localhost:8080/actuator/health shows `UP`

## Files
- **`docker-compose.yaml`**: PostgreSQL 17 box, port 5432, volume for the data; password left blank (`${DB_PASSWORD}`)
- **`.env`**: real name, user, password; read by Docker **and** the app → same values on both sides; not in Git
- **`.env.example`**: same names, fake values; copy it to `.env`
- **`.gitignore`**: keeps `.env` out of Git
- **`application.yaml`**: reads `.env`; address `jdbc:postgresql://localhost:5432/mycitygov` + user + password

```
              .env
             /    \
docker-compose    application.yaml
      |                  |
[PostgreSQL] <-- :5432 -- [app]
```

## Container
- **Image** = template (like a class) · **container** = a running box made from it (like an object)
- Same database on every laptop, one command, nothing installed, easy to throw away
- **Volume** = the data stays when the box is removed

## Why
- Docker: one identical setup on 4 laptops
- A file, not a command: kept in Git
- No password in Git: the brief forbids secrets in the repo; Git never forgets
- Separate process, not H2 inside the app: the brief asks for a separate database

## Check
- `/actuator/health` → `UP` = the app runs **and** reaches the database
- Database stopped → the app stays up, health `DOWN`: alive but not ready
