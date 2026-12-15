# leadflow-booking

One Spring Boot app that runs online booking for every Leadflow grooming client.
Adding a groomer means adding database rows, never copying the project.

## Status

| Phase | What | State |
|---|---|---|
| 0 | Foundation: config from env vars, Flyway, validation, error handling, CORS, health check | ✅ done |
| 1 | Multi-tenant core: Business, Service, Price tables; server-side pricing | next |
| 2 | Booking model + real availability | |
| 3 | Background GHL sync with retries | |
| 4 | Embeddable widget.js | |
| 5 | Deploy + onboard groomer #2 | |

## Run it locally

1. **Make your `.env`.** Copy `.env.example` to `.env` and set real passwords.
   `.env` is git-ignored, so secrets never get committed.

2. **Start MySQL.** Pick one:
   - **Docker:** `docker compose up -d` (creates a `leadflow_booking` database and user from your `.env`)
     If you get *"bind: An attempt was made to access a socket in a way forbidden"*, Windows has reserved that port.
     Run `netsh interface ipv4 show excludedportrange protocol=tcp`, pick a port outside every range, and set `DB_PORT` in `.env`.
   - **Your existing MySQL:** run this once in MySQL Workbench, then set `DB_USERNAME` / `DB_PASSWORD` in `.env` to match:
     ```sql
     CREATE DATABASE leadflow_booking;
     CREATE USER 'leadflow'@'localhost' IDENTIFIED BY 'pick-a-password';
     GRANT ALL PRIVILEGES ON leadflow_booking.* TO 'leadflow'@'localhost';
     ```

3. **Run the app.** In STS: File → Import → Existing Maven Projects → this folder,
   then right-click → Run As → Spring Boot App. Or from a terminal: `mvn spring-boot:run`.

4. **Check it's alive:** open <http://localhost:8080/actuator/health>. You should see `{"status":"UP"}`.

## Run the tests

`mvn test`, or right-click the `src/test/java` folder → Run As → JUnit Test.

## Project layout

```
com.leadflowmint.booking
├── LeadflowBookingApplication.java   entry point
├── config/                           CORS and other app-wide settings
└── common/error/                     one place that shapes every error response
```

New features get their own package (e.g. `business/`, `booking/`, `availability/`)
holding their entity, repository, service, controller and DTOs together.

## Database changes

Never edit the schema by hand and never use `ddl-auto=update`.
Add a new file in `src/main/resources/db/migration/` named `V<next number>__what_it_does.sql`.
Flyway runs it once on startup and records that it ran. Never edit a migration after it has run;
add a new one instead.

This is a ground-up redesign of an earlier single-client version I built for a grooming business. That version worked but had client details, prices and credentials hardcoded. This one serves any number of businesses from one deployment.
