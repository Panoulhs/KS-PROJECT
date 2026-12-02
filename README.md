
# MyCityGov

A portal for digital requests, problem reports and appointments with municipal services.
Distributed Systems project 2026–27, Harokopio University of Athens.

## Team
|   AM    | Name       | Area                                     |
|---------|------------|------------------------------------------|
| 2024078 |ΠΑΝΑΓΙΤΩΤΗΣ-ΑΝΤΩΝΙΟΣ ΠΑΠΑΔΟΠΟΥΛΟΣ | 2. FRONT DOOR
| 2024142 | ΙΑΣΟΝΑΣ-ΡΑΦΑΗΛ ΜΠΑΚΟΣΚΑ |3. THE OUTSIDE CALL|
| 2024040 | ΒΑΣΙΛΗΣ ΚΟΝΤΟΠΟΥΛΟΣ | 1. DATABASE CONFIGURATION|
| 2024042 | ΘΑΛΑΣΣΗΣ-ΑΓΓΕΛΟΣ ΚΡΟΚΟΣ | 4. RUNNING AND CHECKING IT |

## How to run

**You need:** Git, Java 21, Docker Desktop (open and running).

1. **Download** the project:
   ```
   git clone https://github.com/Panoulhs/KS-PROJECT.git
   cd KS-PROJECT
   ```
2. **Settings** (first time only): copy the template, then open `.env` and choose your own passwords.
   ```
   Copy-Item .env.example .env
   ```
   (Mac/Linux: `cp .env.example .env`.) `.env` stays on your laptop; it's never committed.
3. **Start the database** (PostgreSQL in Docker):
   ```
   docker compose up -d
   ```
   Ready when `docker compose logs --tail 5 postgres` shows "ready to accept connections".
4. **Start the app:**
   ```
   cd mycitygov
   .\mvnw.cmd spring-boot:run
   ```
   (Mac/Linux: `./mvnw spring-boot:run`.) Ready when the log shows "Started MycitygovApplication".
5. **Check:** http://localhost:8080/actuator/health shows `"status":"UP"`, with `db` UP.
6. **Log in:** http://localhost:8080/login

   | Role | Username | Password |
   |---|---|---|
   | Citizen | `maria@example.test` | `DEMO_CITIZEN_PASSWORD` from your `.env` |
   | Employee | `employee@example.test` | `DEMO_EMPLOYEE_PASSWORD` from your `.env` |
   | Admin | `admin@example.test` | `DEMO_ADMIN_PASSWORD` from your `.env` |

7. **Stop:** Ctrl+C stops the app · `docker compose stop` stops the database (the data is kept).

More about the database: [docs/DATABASE.md](docs/DATABASE.md).
