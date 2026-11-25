# Dependencies

Made with Spring Initializr (start.spring.io), 18 Nov 2026. Add a line when you add a dependency.

## Base
- **Maven** + wrapper (`mvnw`): same as the lab, nothing to install
- **Java 21**, **Spring Boot 4.1.2**: same as the lab
- **`gr.hua.dit.mycitygov`**, **Jar** (runs with `java -jar`), **`application.yaml`**

## Now
- **Spring Web**: answers web requests (pages + REST API), built-in Tomcat
- **Thymeleaf**: HTML pages
- **Spring Data JPA**: Java objects ↔ database tables, `@Transactional`
- **PostgreSQL Driver**: connects Java to PostgreSQL
- **Validation**: checks input (`@NotBlank`, `@Email`)
- **Actuator**: health check at `/actuator/health`
- **DevTools**: auto-restart while coding
- **Spring Security**: login/logout, URL rules per role, BCrypt passwords (added 22 Nov, area 2)
- `*-test` starters: testing tools (JUnit, Mockito, MockMvc)

## Later
- **Security test**: log in as a role inside tests (area 4)
- **SpringDoc OpenAPI**: Swagger page (area 4)
- **HTTP Client**: calls to the national system (area 3)
- **Testcontainers**: throwaway database for tests (area 4)

## Never
- **Rest Repositories**: opens the database to the web, skips our rules
- **H2**: database inside the app; ours is PostgreSQL, separate
- **Lombok**: hidden code, hard to explain
- **Docker Compose Support**: hides that the database is a separate program

