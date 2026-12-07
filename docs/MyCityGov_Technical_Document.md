<style>
/* Study style (from markdown-study.css), made to travel with this file: VS Code preview, Typora, pandoc HTML/PDF.
   Plain-markdown viewers (e.g. GitHub) ignore it. Light by default; follows VS Code's dark and high-contrast themes.
   "body:is(.vscode-body, *)" matches any body but is as strong as "body.vscode-body", so it beats VS Code's own preview styles. */

/* ---------- Colors ---------- */
:root {
  --bg: #ece8df; --sheet: #fffdf8; --ink: #2b2f36; --muted: #6a707c;
  --accent: #2f5fa8; --accent-soft: #e8eff9; --strong: #1d3f73; --line: #e2dccf;
  --code-bg: #f1ebdf; --code-ink: #9a4313; --row-alt: #faf7f0; --check: #2e7d4f;
  --shadow: 0 2px 18px rgba(60, 50, 30, 0.10);
}
:root:has(body.vscode-dark) {
  --bg: #161a21; --sheet: #1f2430; --ink: #dde2ea; --muted: #9aa3b2;
  --accent: #7fb0ff; --accent-soft: #283349; --strong: #b3cfff; --line: #333b4b;
  --code-bg: #2b3242; --code-ink: #ffbf94; --row-alt: #242a37; --check: #6fd39a;
  --shadow: 0 2px 22px rgba(0, 0, 0, 0.35);
}
:root:has(body.vscode-high-contrast) {
  --bg: var(--vscode-editor-background); --sheet: var(--vscode-editor-background);
  --ink: var(--vscode-editor-foreground); --muted: var(--vscode-editor-foreground);
  --accent: var(--vscode-textLink-foreground); --accent-soft: transparent;
  --strong: var(--vscode-editor-foreground); --line: var(--vscode-contrastBorder);
  --code-bg: transparent; --code-ink: var(--vscode-editor-foreground);
  --row-alt: transparent; --check: var(--vscode-textLink-foreground); --shadow: none;
}

/* ---------- Page ---------- */
html { background: var(--bg) !important; }
body:is(.vscode-body, *) {
  background: var(--sheet); color: var(--ink);
  font-family: "Segoe UI Variable Text", "Segoe UI", system-ui, -apple-system, sans-serif;
  font-size: 15.5px; line-height: 1.72;
  max-width: 900px; margin: 28px auto 60px; padding: 40px 52px 64px;
  border: 1px solid var(--line); border-radius: 14px; box-shadow: var(--shadow);
}
body:is(.vscode-body, *) ::selection { background: var(--accent-soft); }

/* ---------- Headings ---------- */
body:is(.vscode-body, *) :is(h1, h2, h3, h4) {
  font-family: "Segoe UI Variable Display", "Segoe UI", system-ui, sans-serif; line-height: 1.3;
}
body:is(.vscode-body, *) h1 {
  font-size: 2.05em; font-weight: 700; letter-spacing: -0.01em; color: var(--ink);
  margin: 0 0 0.7em; padding-bottom: 0.35em; border-bottom: 3px solid var(--accent);
}
body:is(.vscode-body, *) h1 + p { color: var(--muted); font-size: 0.95em; }
body:is(.vscode-body, *) h2 {
  font-size: 1.36em; font-weight: 650; color: var(--strong); background: var(--accent-soft);
  border: none; border-left: 5px solid var(--accent); border-radius: 0 9px 9px 0;
  padding: 0.45em 0.85em; margin: 2.3em 0 0.9em;
}
body:is(.vscode-body, *) h3 { font-size: 1.14em; font-weight: 650; color: var(--accent); border: none; margin: 1.7em 0 0.5em; }
body:is(.vscode-body, *) h4 { color: var(--muted); }

/* ---------- Text ---------- */
body:is(.vscode-body, *) p { margin: 0.55em 0 0.8em; }
body:is(.vscode-body, *) strong { color: var(--strong); font-weight: 650; }
body:is(.vscode-body, *) a {
  color: var(--accent); text-decoration: underline;
  text-decoration-thickness: 1px; text-underline-offset: 3px;
}

/* ---------- Lists ---------- */
body:is(.vscode-body, *) :is(ul, ol) { padding-left: 1.5em; margin: 0.4em 0 1em; }
body:is(.vscode-body, *) li { margin: 0.3em 0; }
body:is(.vscode-body, *) li::marker { color: var(--accent); font-weight: 600; }
body:is(.vscode-body, *) .contains-task-list { padding-left: 0.3em; }
body:is(.vscode-body, *) .task-list-item { list-style: none; }
body:is(.vscode-body, *) .task-list-item input[type="checkbox"] {
  accent-color: var(--check); width: 1.05em; height: 1.05em; margin: 0 0.55em 0 0; vertical-align: -0.15em;
}

/* ---------- Code ---------- */
body:is(.vscode-body, *) code { font-family: "Cascadia Code", "Cascadia Mono", Consolas, monospace; font-size: 0.87em; }
body:is(.vscode-body, *) :not(pre) > code {
  background: var(--code-bg); color: var(--code-ink); padding: 0.12em 0.42em; border-radius: 5px;
}
body:is(.vscode-body, *) pre {
  background: var(--code-bg); border: 1px solid var(--line); border-radius: 9px; padding: 0.9em 1.1em;
}
body:is(.vscode-body, *) pre code { color: var(--ink); }

/* ---------- Tables ---------- */
body:is(.vscode-body, *) table {
  border-collapse: separate; border-spacing: 0; width: 100%; margin: 1em 0 1.7em;
  border: 1px solid var(--line); border-radius: 10px; overflow: hidden;
  font-size: 0.94em; line-height: 1.55;
}
body:is(.vscode-body, *) table th {
  background: var(--accent-soft); color: var(--strong); font-weight: 650; text-align: left;
  padding: 0.65em 0.85em; border: none; border-bottom: 2px solid var(--accent);
}
body:is(.vscode-body, *) table td {
  padding: 0.6em 0.85em; border: none; border-top: 1px solid var(--line); vertical-align: top;
}
body:is(.vscode-body, *) table tbody tr:first-child td { border-top: none; }
body:is(.vscode-body, *) table tbody tr:nth-child(even) td { background: var(--row-alt); }
body:is(.vscode-body, *) table td:first-child { font-weight: 600; }

/* ---------- Dividers, quotes, foldable answers ---------- */
body:is(.vscode-body, *) hr {
  border: 0; height: 2px; margin: 2.8em 0;
  background: linear-gradient(to right, transparent, var(--line) 12%, var(--line) 88%, transparent);
}
body:is(.vscode-body, *) blockquote {
  margin: 1em 0; padding: 0.6em 1em; background: var(--accent-soft);
  border-left: 4px solid var(--accent); border-radius: 0 9px 9px 0; color: var(--ink);
}
body:is(.vscode-body, *) details {
  margin: 1em 0; padding: 0.55em 1em; background: var(--row-alt);
  border: 1px solid var(--line); border-radius: 9px;
}
body:is(.vscode-body, *) summary { cursor: pointer; font-weight: 650; color: var(--accent); }
body:is(.vscode-body, *) details[open] summary { margin-bottom: 0.5em; }
</style>

# MyCityGov · Technical document v0.1

<!-- Who writes what and exactly what goes in each section: MyCityGov_Deliverable_1.md.
     Each area pastes its part under its own headings. Diagrams live in Diagrams/ (.drawio + exported .png). -->

## 1. Cover

**MyCityGov: a portal for digital requests, problem reports and appointments with municipal services**

Distributed Systems · Harokopio University of Athens · academic year 2026–27 · Topic 6
Technical document **version 0.1** (Deliverable 1) · December 2026
Repository: github.com/Panoulhs/KS-PROJECT

**Team and who did what**

| Student ID | Name | Area | In this document | Pull requests |
|---|---|---|---|---|
| 2024040 | ΒΑΣΙΛΗΣ ΚΟΝΤΟΠΟΥΛΟΣ | 1 · data, database, business rules | sections 2, 3.1, 6 | #8 |
| 2024078 | ΠΑΝΑΓΙΩΤΗΣ-ΑΝΤΩΝΙΟΣ ΠΑΠΑΔΟΠΟΥΛΟΣ | 2 · login, permissions, web pages | sections 3.2, 4.2, 5.1 (D1), 7.1 | #2, #3 |
| 2024142 | ΙΑΣΟΝΑΣ-ΡΑΦΑΗΛ ΜΠΑΚΟΣΚΑ | 3 · the national system and our caller | sections 8, 9 | – |
| 2024042 | ΘΑΛΑΣΣΗΣ-ΑΓΓΕΛΟΣ ΚΡΟΚΟΣ | 4 · running and checking it: REST API, tests, Docker, README | sections 4.1, 5.2 (D3), 5.3, 7.2, 10, 13; put the document together | #1, #4, #5 |

Each area's lead designs it, writes most of its code and its part of this document, and presents it. Another area
reviews every pull request, so all four of us can explain every part. All four read the whole document before it was
sent.

## 2. Problem and scope
⟨area 1⟩

## 3. Functional requirements

### 3.1 Use cases, rules R1–R5, D-1 to D-3
⟨area 1⟩

### 3.2 Roles × actions (area 2)

We store three roles: `CITIZEN`, `EMPLOYEE` and `ADMIN` (the `Role` enum). A **visitor** is anyone who isn't logged
in. Anything the table doesn't allow, the server refuses, and the admin does not get the citizen's or the employee's
rights.

**Who may do what** (proposal: UC13–UC15 are the three new use cases, numbered until the final list)

| UC | Use case | Visitor | Citizen | Employee | Admin |
|---|---|:---:|:---:|:---:|:---:|
| UC1 | Register as a citizen | Yes | No | No | No |
| UC1 | Log in (anyone with an account) | Yes | No | No | No |
| UC1 | Log out | No | Yes | Yes | Yes |
| UC2 | Browse the service catalog | Yes | Yes | Yes | Yes |
| UC3 | Submit a request and upload its documents | No | Yes | No | No |
| UC4 | Track own requests and problem reports | No | Yes | No | No |
| UC5 | Submit a problem report | No | Yes | No | No |
| UC6 | Book, view or cancel own appointments | No | Yes | No | No |
| UC7 | Filter the department's requests, see the overdue ones | No | No | Yes | No |
| UC8 | Assign a request, change its status, comment | No | No | Yes | No |
| UC9 | Approve or reject a request, with a reason | No | No | Yes | No |
| UC10 | Manage the department's appointments | No | No | Yes | No |
| UC11 | Manage departments, request types and working hours | No | No | No | Yes |
| UC12 | View statistics | No | No | No | Yes |
| UC13 | Handle a problem report | No | No | Yes | No |
| UC14 | Review a document (employee) / upload a replacement (citizen) | No | Yes | Yes | No |
| UC15 | Check / retry an external action whose reply was lost | No | No | Yes | No |

UC15: an employee of the request's department presses Check / retry. An automatic job may be added later as an
extension.

**What each role may see**

| Role | Sees |
|---|---|
| Visitor | The service catalog only. |
| Citizen | Only their own requests, documents, appointments and problem reports; the catalog and the free slots. |
| Employee | Only their department's requests, documents, appointments and problem reports, and only the citizen data needed to process them. |
| Admin | The configuration (departments, request types, working hours) and statistics as counts; not what citizens wrote in their requests. |

**The rules behind the table**
- **Employees see only their department** (agreed 7 Dec), not the whole municipality: each person sees only what their
  job needs (least privilege). This needs a `Department` and a department for each employee (section 6).
- **"Who is asking" comes from the login** (the session or the token), never from an ID the browser sends.
- **A document follows its request:** whoever may see the request may see its documents.
- **Registration always creates a `CITIZEN`:** the role is never taken from the form.
- **Hiding a button is not security:** every rule is checked on the server (section 7.1).

## 4. Non-functional requirements

### 4.1 Availability, latency, integrity, SLO

*Status: these are our targets for the finished system (proposal). Nothing is measured yet.*

**What we promise, and how we will check it**

| ID | What we promise | How we will check it |
|---|---|---|
| NFR-01 · Availability | If the national system is down or slow, the rest of MyCityGov still works: the catalog, tracking and appointments. A submit says "try again later". An approval is saved and says "waiting for confirmation". | We stop the national system and use the app. Readiness must stay UP (section 10.4). |
| NFR-02 · Recovery | If PostgreSQL stops and starts again, the app works again by itself, without a restart, and no data is lost. | We stop and start PostgreSQL. Readiness goes DOWN, then UP again by itself, and our old data is still there. (Already tried by hand.) |
| NFR-03 · Latency | Nobody waits forever. Every call to the national system has a time limit, so a submit gets an answer within about 10 s at most (section 8.5). | We make the national system slow on purpose (its `DELAY` switch). The submit must answer 504 within about 10 s. |
| NFR-04 · Integrity | A submit is saved completely or not at all. Two submits at the same moment get different protocol numbers (D-1). A request never gets two certificates (D-2). | We break a submit halfway: nothing is left in the database. We send many submits at once: all numbers are different. We lose a reply on purpose (`DROP_REPLY`), then press Check / retry: still one certificate. |


**Our SLO: submits that work and are fast (proposal)**

An SLO is a target we set for ourselves, written as a number we can measure. Ours:

> **99 % of submits get a proper answer within 2 seconds, counted over the last 30 days.**

- **What we count:** every submit (`POST /api/v1/requests`). It is *good* if the answer came within 2 s and is not an
  error (not 5xx). A "no" is a good answer: "you are not registered" (409) means the system worked.
- **Bad even when it isn't our fault:** if the national system is down and the citizen gets 503, it counts as bad. The
  citizen doesn't care whose fault it was.
- **Why 99 % and not 100 %:** networks drop and other systems fail; 100 % is impossible.
- **The data we need:** for every submit, its status code and how long it took. Spring Boot Actuator already counts
  this for every request (`http.server.requests`).
- **Where we keep it:** outside the app , because the app's own counters go back to zero when it
  restarts. Then: good submits ÷ all submits in the last 30 days. This measured number is called the **SLI**.
- **The error budget:** the 1 % that may go wrong. With 10,000 submits a month, 100 may be bad. While budget is left,
  we add features; when it runs out, we fix reliability first.

**SLO vs SLA.** An **SLO** is our own internal target: if we miss it, nobody punishes us; we fix things. An **SLA** is
a contract with the customer (here, the municipality): if we miss it, there is a penalty, such as money back. So we
would sign an SLA lower than our SLO (e.g. 98 %). Then, when we start missing our own 99 %, we still have time to fix
it before we break the contract.

### 4.2 Security (area 2)

| ID | Security requirement | Planned verification |
|---|---|---|
| SEC-01 | Protected operations shall require authentication and the appropriate role. REST authentication failures return 401; authenticated users with the wrong role receive 403. Browser requests without authentication redirect to login; wrong-role access receives 403. | Send requests to an employee-only page/API as a visitor, a citizen and an employee. Verify the expected status or redirect and that denied write operations do not change the database. Repeat for an admin-only operation. |
| SEC-02 | Citizens shall access only their own private records. Employee access shall be limited to their department. Direct URLs, document operations and API calls shall enforce the same policy. | Seed two citizen accounts and two departments. Create a request for citizen B; authenticate as A and attempt to list, read or modify B's data by changing identifiers. Verify no data is disclosed, direct cross-owner lookup returns 404, and no unauthorized mutation occurs. Repeat with an employee outside the request's department. |
| SEC-03 | Passwords shall be stored as BCrypt hashes. Database credentials, demo passwords and the JWT signing key shall be supplied through private configuration and never committed or logged. Web session cookies and JWTs shall not be exposed in logs; invalid/expired JWTs shall be rejected. | Inspect stored password hashes and tracked configuration; verify `.env` is ignored and `.env.example` contains placeholders only. Attempt authentication using a wrong password, a modified JWT and an expired JWT. Verify logout invalidates the browser session. |

These are acceptance criteria for the planned system. Existing role-based page restrictions and BCrypt configuration have been inspected in source; the full verification suite has not yet been executed. Area 2 will define the security cases and coordinate automated coverage with Area 4.

## 5. Architecture

### 5.1 D1: system context (area 2)

![D1 — MyCityGov system context](Diagrams/D1_System_Context.png)

**Figure X: D1 — MyCityGov system context diagram.**

MyCityGov is a Spring Boot application that serves HTML pages to users and will expose a REST/JSON API to programmatic clients. PostgreSQL is a separate process within our system boundary, whereas browsers, API clients and the simulated National System are external to it. The application communicates with PostgreSQL through JDBC over TCP and will call the National System over HTTP using REST/JSON. Dashed trust boundaries mark where client inputs and external service responses must be authenticated as applicable and validated before use. The API client and National System connections show the planned architecture rather than completed integration.

| Design question | Answer |
|---|---|
| What is inside and outside our system? | Inside: the MyCityGov application and its PostgreSQL database. Outside: user browsers, REST API clients and the simulated National System, treated as a separate service with its own data. |
| Which arrows are network calls? | Browser ↔ application: HTTP/HTML and form data; API client ↔ application: HTTP/REST/JSON and Bearer JWT; application ↔ PostgreSQL: JDBC over TCP; application ↔ National System: HTTP/REST/JSON. All four links cross process boundaries; the actor-to-browser connections indicate usage, not network calls. |
| What can be slow? | Client network latency, application processing, database queries or lock contention, and National System response time. |
| What can fail? | Client or service connectivity, authentication/authorization, database availability or transactions, external service timeouts, HTTP errors or invalid responses. |

Local development uses HTTP on localhost. HTTPS is proposed for non-local deployment to protect credentials, cookies and tokens in transit. Final deployment details belong to D3 (Area 4); the external API failure policy belongs to Area 3.

### 5.2 D3: deployment (area 4)

![D3 — MyCityGov deployment](Diagrams/D3_Deployment.png)

**Figure X: D3 — MyCityGov deployment diagram (target for v1.0).**

One Docker host (today our laptop) runs three containers on one Docker network: the MyCityGov app (port 8080),
PostgreSQL 17 (port 5432), whose data lives in the volume `mycitygov-db-data`, and the pretend national system
(port 8081). The browser reaches the app over HTTP; the app reaches PostgreSQL with JDBC over TCP and the national
system with HTTP + JSON, with a token and timeouts. Inside the network, containers find each other by service name
(`postgres`, `national-system`). The numbered steps follow one request, UC3: the browser sends the form ①, the app
asks the national system whether the citizen is registered ②, saves the request and its protocol number in one
transaction ③, and returns a page with the protocol number ④. Today only PostgreSQL runs in Docker; the app runs on
the laptop with `mvnw` and reaches the database at `localhost:5432` (section 10).

| Design question | Answer |
|---|---|
| What is inside and outside our system? | Inside: the app, PostgreSQL and its volume. Outside: the browsers and the national system (we build a pretend one, but treat it as a black box: section 8). |
| Which arrows are network calls? | All three: browser → app (HTTP), app → PostgreSQL (JDBC over TCP), app → national system (HTTP + JSON). Each one crosses a process boundary, even when all three run on one laptop. The volume is the database's disk, not a network call. |
| What can be slow? | The national system (read timeout 5 s, section 8); PostgreSQL under load or waiting for a lock; the user's network. |
| What can fail? | The national system: offline → 503, too slow → 504, nothing saved. PostgreSQL: readiness turns DOWN and nothing can be saved. The app itself: liveness turns DOWN and it is restarted (section 10.4). The data survives a container restart because it lives in the volume. |

### 5.3 Code structure and initial repository (area 4)

Our repository is github.com/Panoulhs/KS-PROJECT. It holds the app (`mycitygov/`), `docker-compose.yaml`,
`.env.example`, the `README.md` with "How to run", and short notes in `docs/`.

**The packages** (in `mycitygov/src/main/java/gr/hua/dit/mycitygov/`) are our layers, the same as in the instructor's
labs: a request comes in at `web`, the rules live in `core/service`, and the data is read and saved in
`core/repository`. A controller never talks to the database directly.

```
config/            security settings: login, who may open which page
web/ui/            controllers for the HTML pages (login, one dashboard per role)
web/rest/          controllers for the REST API (empty for now)
core/model/        the entities: our tables as Java classes
core/repository/   reading and saving entities in PostgreSQL
core/service/      the business rules (R1–R5)
core/port/         the interface to the national system (section 8)
exception/         our own errors (not found, business rule broken)
```

**What we merged so far** (each through a pull request on GitHub):

| PR | Date | Area | What |
|---|---|---|---|
| #1 | 19 Nov | 4 | PostgreSQL 17 in Docker; passwords in `.env`, never in Git |
| #2 | 23 Nov | 2 | login with roles, one dashboard page per role |
| #3 | 23 Nov | 2 | notes for the web pages (`docs/WPCOMM.md`) |
| #4 | 25 Nov | 4 | notes on the dependencies and the project structure |
| #5 | 2 Dec | 4 | the empty packages, the health check with the database, `.editorconfig`, "How to run" in the README |
| #6, #7 | 2 Dec | all | the team table in the README |
| #8 | 2 Dec | 1 | the first entities, repositories and services (users, requests, comments, documents, appointments) |

What works today: login with the three demo users, a page for each role, and the health check with the database.


## 6. Data model
⟨area 1⟩

## 7. API and security

### 7.1 Authentication and authorization (area 2)

#### Web authentication (current implementation)

`WebSecurityConfig` configures Spring Security form login at `/login`. After successful authentication, Spring Security establishes a server-side session and the browser sends its `JSESSIONID` cookie with subsequent requests. `AuthPageController` redirects `/dashboard` to `/citizen/dashboard`, `/employee/dashboard` or `/admin/dashboard` according to the authenticated role. Invalid credentials redirect to `/login?error`.

Logout at `/logout` invalidates the HTTP session, deletes `JSESSIONID` and redirects to `/login?logout`. The current application uses temporary in-memory demo users (`InMemoryUserDetailsManager`) and has no configured persistent session store; restarting the application is therefore expected to require a new login. BCrypt is used to encode the demo passwords provided through configuration. Browser form requests retain Spring Security's default CSRF protection.

Database-backed authentication is planned: the `users` table and `UserRepository` will replace temporary in-memory users, with BCrypt hashes stored in `User.password`. The login identity will be mapped to the corresponding persistent `User.id` and server-assigned `Role`.

#### REST authentication (planned)

The `/api/**` security chain will be stateless and separate from the session-based web chain. API paths will use the team's `/api/v1/...` convention. `POST /api/v1/auth/tokens` (agreed with Area 4; section 7.2) will accept credentials and return a signed, expiring JWT after successful authentication. The client will include `Authorization: Bearer <token>` with subsequent requests.

The server will verify the signature, expiration and expected token claims before establishing an authenticated security context. A token will identify the user and carry server-issued role information; a proposed access-token lifetime is 15 minutes. Clients will authenticate again after expiry. API requests will not depend on `JSESSIONID`, create authentication sessions or redirect to HTML login. Separate security filter chains will ensure that API paths cannot fall through to the browser session policy. CSRF protection remains enabled for session-based web forms; the Bearer-only stateless API does not use ambient cookie credentials. HTTPS is proposed for non-local deployment.

The web interface uses sessions because the browser manages a session cookie and logout can invalidate the server-side session immediately. JWTs allow programmatic clients to authenticate each request without maintaining a server-side session; the API still accesses PostgreSQL for application data. A JWT is not encrypted by default and must not contain confidential personal data. Browser logout does not revoke already-issued API tokens; token revocation and role-change handling must be agreed before v1.0 (proposal: validate current account status and role for protected operations).

#### Authorization and resource ownership

Spring Security will enforce role-based access at the HTTP security layer, and service-layer checks will enforce ownership and department scope. `WebSecurityConfig` already restricts `/citizen/**`, `/employee/**` and `/admin/**` to their corresponding roles. The UI may hide unavailable actions for convenience, but this is not a security boundary.

For citizen requests, the authenticated identity must determine `citizenId`; the client cannot select a different owner. `CitizenRequestService.getOwned(requestId, citizenId)` already uses `CitizenRequestRepository.findByIdAndCitizenId` and throws `ResourceNotFoundException` for absent or non-owned requests. `findByCitizen`, appointment booking/cancellation and document upload must likewise use a trusted identity. Document listing/download/review and employee status changes must be guarded through their parent request and department scope. Department-only employee access is agreed (7 Dec); Area 1's data model adds `Department` and each employee's department (section 6). Unscoped service lookups and methods accepting actor IDs must not be exposed directly without authorization.

| Scenario | Planned REST response |
|---|---|
| Missing, invalid or expired token on a protected operation | 401 Unauthorized |
| Valid authentication but wrong role for the operation | 403 Forbidden |
| Requested resource does not exist or is outside the caller's ownership/scope | 404 Not Found |
| Correct role and authorized access to an existing resource | Appropriate 2xx response (e.g. 200 for a successful read) |

A citizen requesting another citizen's private resource receives the same 404 response as for a nonexistent resource, without revealing whether it exists. For HTML pages, unauthenticated users are redirected to `/login`, wrong-role access receives 403, and out-of-scope resources should receive 404. REST exception handling will map `ResourceNotFoundException` to a consistent 404 response without internal details.

#### Secrets and password management

The existing `.env.example` documents `DB_NAME`, `DB_USERNAME`, `DB_PASSWORD` and the three `DEMO_*_PASSWORD` settings using placeholders. `.gitignore` excludes `.env`, and `application.yaml` imports local `.env` configuration. The actual passwords remain in a private local `.env` file or injected environment variables. User passwords in PostgreSQL will be stored as BCrypt hashes, not plaintext or reversible encryption.

For JWT signing, a new configuration variable such as `JWT_SIGNING_KEY` is proposed. The real key must be generated securely and stored only in private configuration; `.env.example` will document the variable without a usable secret. Credentials, keys and tokens must not be committed or logged. The National System's service credential is separate from user JWTs and is managed with Area 3.

#### Current status and verification

Source inspection confirms form login, role-based dashboards, BCrypt demo credentials and session logout. The repository does not yet contain an implemented JWT security chain or REST authentication controller. Ownership helper methods are present, but complete identity binding, department checks and end-to-end 401/403/404 mapping remain planned. See SEC-01–SEC-03 in Section 4 for the verification criteria. The token endpoint is `POST /api/v1/auth/tokens` (section 7.2); the token policy is still a proposal.

#### Area 2 contribution and declaration (for the report)

- **Contribution:** Area 2 form-login and role-based web security are present in the repository; the permissions matrix, security requirements, D1 context diagram and API security design have been drafted for v0.1 with AI assistance.
- **AI usage:** ChatGPT inspected the repository in read-only mode, drafted the Markdown sections and generated the editable D1 diagram and its PNG preview. The author must review and verify the content before submission.
- **PRs/commits:** [PR #2 — role-based web security](https://github.com/Panoulhs/KS-PROJECT/pull/2); [PR #3 — run instructions](https://github.com/Panoulhs/KS-PROJECT/pull/3). Confirm which are personal contributions and add any other relevant links.

### 7.2 Endpoint list (area 4)

*Status: plan (proposal). Only the endpoints the other sections already use; the full list follows in v1.0, as
each use case is built. Every path starts with `/api/v1`; JSON in and out. "Who is asking" comes from the token,
never from the URL or the body.*

**Rules for every endpoint** (the codes of section 7.1):
- No token or a bad one → 401 · wrong role → 403 · someone else's resource, or outside the employee's department → 404.
- Bad input → 400 · the input is fine but clashes with the current state → 409 · our database fails → 500.
- The national system fails: 502 / 503 / 504 for a submit (UC3) or a check (UC15), and nothing changes. An approval
  (UC9) is saved anyway and answers 202 (section 8).
- One error body everywhere: Spring's `ProblemDetail` (status, title, detail, and the field errors for a 400).

| UC | Endpoint | Who | Works | Refused (besides the rules above) |
|---|---|---|---|---|
| UC1 | `POST /auth/tokens` | anyone with an account | 200 + JWT | wrong e-mail or password → 401 |
| UC3 | `POST /requests` (form fields + files) | citizen | 201 + protocol number | missing document → 400 · type hidden meanwhile → 409 · not registered in the national system → 409 |
| UC4, UC7 | `GET /requests/{id}` | citizen (own), employee (own department) | 200 | – (someone else's → 404, as in the rules) |
| UC9 | `POST /requests/{id}/decisions` | employee | 200 if the certificate is final (CONFIRMED or FAILED) · 202 if still open (PENDING or UNKNOWN); the body always carries the status | no reason given → 400 · already decided by another employee → 409 |
| UC15 | `POST /requests/{id}/certificate-checks` | employee | 200 + certificate status | nothing to check, or another check at the same moment → 409 |

- Paths are plural nouns, as in the labs. An action with rules is a noun too (`decisions`,
  `certificate-checks`): each call creates a record of that action.
- No logout endpoint: a JWT expires by itself.
- The approval carries no key of its own: a second approval is refused with 409 (`@Version`). The Idempotency-Key
  belongs to our call to the national system (section 8).
- Employees see only their own department (agreed 7 Dec, section 3.2).

## 8. External service

*Status: proposal. The contract and the policy can still change; items marked (proposal) are our own choices.*

### 8.1 Business story

MyCityGov handles citizens' requests for municipal certificates. It does not hold the official registry and cannot issue
the official certificate itself: a **national system** does both. We call it twice in the life of a request.

| Use case | Call | Question or action | Data we use |
|---|---|---|---|
| UC3 · a citizen submits a request | **GET** citizen | Is this citizen registered in the municipality? | the `taxId` from the logged-in citizen's own record (never from the form) |
| UC9 · an employee approves it | **POST** certificate | Issue the official certificate | protocol number, `taxId`, request type |

- The GET runs **before** the submit transaction. Registered → the request is saved and gets a protocol number. Not
  registered → 409, nothing saved. No usable answer → 502/503/504, nothing saved.
- The POST runs **after** the approval is saved. **Rejecting a request calls nothing.**

*Example (fake data):* Maria (`taxId` 000000001) asks for a certificate of permanent residence. MyCityGov asks whether she
is registered, saves the request and gives her a protocol number. An employee approves it with a justification, and
MyCityGov asks the national system to issue the certificate.

### 8.2 How it runs

The national system is **our own pretend system**: a separate Spring Boot program in the `national-system/` folder of the
repository, with its own `pom.xml`, **port 8081** and its own in-memory data (fake citizens, certificates, idempotency
keys). It runs as a separate process from our app (port 8080). Its **Swagger UI is the published contract**. To our app
it is a black box, known only through that contract.

The four questions, for this call only: *inside/outside:* our app and PostgreSQL are inside, the national system is
outside · *network call:* app → national system, HTTP/JSON · *can be slow:* the national system · *can fail:* the national
system, and our app between two steps.

### 8.3 The contract (v1)

**General**
- Base URL from `NATIONAL_SYSTEM_BASE_URL` (local: `http://localhost:8081`). JSON, UTF-8, times in ISO 8601 UTC. Paths
  in the style `/api/v1/<plural-noun>`.
- Every endpoint needs `Authorization: Bearer <token>` (proposal: one fixed token, not a JWT: simplest way to secure the
  call). The token is read from the **`NATIONAL_SYSTEM_TOKEN`** variable in `.env`, by both programs. It is never in Git,
  logs or screenshots; `.env.example` holds a placeholder. The national system compares the received token with its own
  configured value; missing or wrong → 401. It is a separate credential from our users' logins.
- Error body (Spring `ProblemDetail` plus a `code` field):
```json
{ "title": "Conflict", "status": 409, "detail": "This idempotency key was used with a different request.", "code": "KEY_REUSED" }
```

#### GET /api/v1/citizens/{taxId}
Is the citizen registered in this municipality? `taxId` is a fake 9-digit string.

**Response 200** (the only way to say "not registered" is `registered: false`; there is no 404 for citizens)
```json
{ "taxId": "000000001", "registered": true }
```
| Status | `code` | Meaning |
|---|---|---|
| 200 | none | Answer in the body: `registered` true or false (an unknown `taxId` gives false) |
| 400 | `INVALID_REQUEST` | `taxId` is not 9 digits |
| 401 | `UNAUTHORIZED` | Token missing or wrong |
| 500 / 503 | `SERVER_ERROR` / `UNAVAILABLE` | National system failure |

#### POST /api/v1/certificates
Issues a certificate. **Headers:** `Authorization`, `Content-Type: application/json`, `Idempotency-Key: <UUID>` (required).

**Request** (all three fields required)
```json
{ "protocolNumber": "CG-2026-A1B2C3D4", "taxId": "000000001", "requestType": "RESIDENCE" }
```
**Response 201** (issued now) or **200** (a repeat: same key, same body; the earlier result, nothing new issued)
```json
{ "certificateId": "CERT-000001", "protocolNumber": "CG-2026-A1B2C3D4", "taxId": "000000001",
  "requestType": "RESIDENCE", "issuedAt": "2026-12-10T09:30:00Z" }
```
| Status | `code` | Meaning |
|---|---|---|
| 201 | none | Certificate issued now |
| 200 | none | Same key + same body: the existing result, no new certificate |
| 400 | `INVALID_REQUEST` | Missing or invalid field, or missing key |
| 401 | `UNAUTHORIZED` | Token missing or wrong |
| 409 | `KEY_REUSED` | Same key, **different** body |
| 409 | `CERTIFICATE_EXISTS` | New key, but this protocol number already has a certificate (the second guard, proposal) |
| **422** | `CITIZEN_NOT_REGISTERED` | **The business refusal** (proposal): the request is well formed but refused. It is the only answer that makes our action FAILED |
| 500 / 503 | `SERVER_ERROR` / `UNAVAILABLE` | Failure; the caller must not assume nothing happened |

**Guarantees:** at most one certificate per key and per protocol number; the check and the save are one atomic step, so
two simultaneous requests cannot both issue. The result of a key, a certificate **or** the 422 refusal, is stored:
the same key gets the same answer again. A 5xx is not stored.

#### GET /api/v1/certificates?protocolNumber={protocolNumber}
Used by Check / retry to find out what happened after an uncertain POST. **200** returns a list with zero or one
certificate (same fields as above). `[]` means none exists **at this moment**; a POST still being processed could finish
later. Also 400, 401, 500, 503 as above.

**Limit:** all data is in memory; a restart erases certificates **and** keys (see 9.5).
**Trade-off:** the `taxId` is part of the GET path. We hide it in our own logs, but it still appears in the national
system's access logs; a real system would put it in a header or body, or use an opaque id.

### 8.4 Our caller

Our services depend on an interface, the port **`NationalSystemPort`** (proposal for its methods: `findCitizen(taxId)`,
`issueCertificate(idempotencyKey, request)`, `findCertificatesByProtocolNumber(protocolNumber)`). Only the adapter
**`NationalSystemPortImpl`** makes HTTP calls and turns the outcome of each call into a clear result for the service. For the POST there are four: issued (CONFIRMED), refused
(FAILED), never reached (PENDING) or uncertain (UNKNOWN); 9.1 explains the three kinds of failure behind them. Why:
- **No HTTP code in services:** the remote system stays replaceable, and the services can be tested with a fake port.
- **No HTTP call inside a DB transaction:** a slow call would hold a database connection and locks while it waits, and a
  rollback cannot cancel what the remote system did, so mixing the two would only give false confidence.

### 8.5 The policy

**Timeouts.** Connect **2 s**, read **5 s** per attempt (the same as the instructor's Lab 7 caller): opening a local
connection should take far less, and 5 s allows a slow reply without keeping a page waiting for long. They are starting
values, kept configurable and to be confirmed in tests (proposal).

**Total limit for one citizen submit.** Three full attempts of 7 s (2 s + 5 s) plus waits could take 22.5 s, too long for a
form. So the whole GET step has a **10 s deadline**, and each attempt gets only the time left before it: its connect and
read timeouts are cut to fit, and no new attempt starts when no time is left (proposal). Worst case: attempt 1 uses 7 s,
a 0.5 s wait follows, attempt 2 has the remaining 2.5 s and ends at 10 s; a third attempt happens only if the earlier
ones fail fast. So the user never waits more than 10 s. Area 4's latency SLO for submitting a request must fit inside
this limit.

**GET retries** (a GET changes nothing, so repeating it cannot cause a second effect): at most **3 attempts** (fewer if the 10 s deadline is reached); waits of
0.5 s then 1 s, each varied randomly by ±20 % (jitter) so many callers do not retry at the same moment. Retry on: connect
failure, timeout, connection reset, 500, 502, 503, 504. Do **not** retry on a valid answer (`registered` true or false),
400, 401 or an invalid reply (proposal).

**POST.** **One attempt** during the approval, no automatic retry. A repeat only happens through **Check / retry**, with
the **same key and the same body**, at most **3 POSTs in total** per action (the count is saved before each POST). Why
only with the same key: after a lost reply we cannot tell whether the certificate exists. With the same key, a system
that honours it returns the earlier result and issues nothing new; with a new key it would see a new operation.

**Check / retry** (`POST /api/v1/requests/{id}/certificate-checks`): 1. GET the certificates by protocol number. 2. Found
→ CONFIRMED. 3. Empty → the same POST with the same key and body, if fewer than 3 POSTs so far (saved before sending, the
outcome saved after, as in the approval). 4. The GET fails → no change. After 3 POSTs a Check only does the GET and the
employee sees "needs manual follow-up".

### 8.6 Outcomes

Each approval has one **ExternalAction** (request UNIQUE, idempotency key UNIQUE and never changed, status, attempts,
version).

| Status | Meaning | Employee sees (page) | Citizen sees (page) |
|---|---|---|---|
| PENDING | Saved; the POST may not have been sent yet (after a crash it may have been) | "Approved. Certificate not confirmed yet." | "Approved. Certificate pending." |
| UNKNOWN | The certificate may or may not exist | "Approved. Awaiting confirmation; the certificate may already exist." | "Approved. Certificate pending." |
| CONFIRMED | We know the certificate exists (final) | "Certificate issued" + id | "Approved. Certificate issued." |
| FAILED | The national system clearly refused (final) | "Approved, but the certificate was refused" + reason | "Approved. The certificate needs attention from an employee." |

PENDING and UNKNOWN are both "open": never shown as issued or failed, and both go through Check / retry. We never show
"certificate issued" unless the status is CONFIRMED. Once an action is UNKNOWN, a connection failure keeps it UNKNOWN and
never moves it back to PENDING, because an earlier attempt may have worked.

**A business "no" is different from "system unavailable"** (at submission):

| What the national system did | Our API | Page text |
|---|---|---|
| `registered: false` | **409** | "You are not registered in this municipality. The request was not submitted." |
| Read timeout, 504 | **504** | "The national system did not answer in time. The request was not submitted; try again later." |
| Connect failure, 500, 503 | **503** | "The national system is unavailable. The request was not submitted; try again later." |
| Invalid reply, 502, 400, 401, anything else | **502** | "We could not verify your registration. The request was not submitted." |

**What 200 and 202 mean.** For `POST /api/v1/requests/{id}/decisions`: **200** if the certificate is CONFIRMED, **202** if
it is not known yet (PENDING, UNKNOWN). Both mean "**the approval was saved**", never "certificate issued": the body always
carries the certificate status. A FAILED certificate returns 200 with status FAILED in the body (proposal; the approval
itself was saved). For Check / retry: 200 + status · 404 not your department · 409 nothing to check, or another check at
the same moment (`@Version`) · 502/503/504 national system failed, status unchanged.

![ExternalAction states](Diagrams/Figure_8-1_ExternalAction_States.png)

**Figure X: the states of an ExternalAction, our record of the certificate request to the national system.**

An approval creates one ExternalAction in PENDING, saved in the same transaction as the approval, before any call is
made. If the POST never reaches the national system, the action stays PENDING; if we get no usable answer (read timeout,
5xx, broken reply), it moves to UNKNOWN, because the certificate may already exist, and it never goes back to PENDING.
Both open states end in CONFIRMED when a POST returns a certificate or the Check's GET finds one, and in FAILED only when
the national system clearly refuses (422). Errors on our side (400, 401, a reused key, `CERTIFICATE_EXISTS`) and a
failed Check change nothing; after 3 POSTs, Check / retry only does the GET and the employee sees "needs manual
follow-up".

### 8.7 The lost reply, step by step

The certificate is issued, but the reply never arrives (demo: fault switch `DROP_REPLY`).
1. The employee approves. **Transaction 1** commits: request APPROVED, ExternalAction PENDING with key K, attempts = 1.
2. After the commit, our app sends `POST /api/v1/certificates` with K, outside any transaction.
3. The national system issues the certificate, but the reply is held or lost.
4. After the 5 s read timeout, **transaction 2** saves UNKNOWN. The API answers **202** with status UNKNOWN; the page says
   "awaiting confirmation". The request stays APPROVED.
5. Later, an employee of the department presses **Check / retry**. Our app sends
   `GET /api/v1/certificates?protocolNumber=...`.
6. The certificate is found → status CONFIRMED, API 200. (If the list were empty, the same POST would be sent again with
   the same K and the same body, if fewer than 3 POSTs were made.)

**Why there is still exactly one certificate:** the Check asks before it sends; a repeated POST carries the same key K,
so the national system returns the stored result; the national system also allows only one certificate per protocol
number; and one ExternalAction per request prevents a second action on our side. (This becomes diagram D6 in January.)

## 9. Failures and resilience

*Status: planned behaviour; nothing is implemented or tested yet.*

### 9.1 Why failures matter

MyCityGov and the national system are separate programs connected by a network. A call can be slow, can fail, and can
leave us **not knowing whether the other side did the work**. We group failures into three kinds:
1. **It never reached them** (connection refused, connect timeout): nothing happened there.
2. **They answered with a refusal or an error:** a clear business refusal means nothing happened; a 5xx does **not** prove
   that.
3. **No usable answer** (read timeout, connection reset, broken reply): it may or may not have happened.

So a 5xx or a timeout on the POST gives UNKNOWN, never FAILED. We never hide from the user that an outcome is uncertain.

### 9.2 Failure table

(API = our API's status code; page = the text the user reads. Details of the texts: 8.6.)

| # | Failure | What happens / what we do | User gets | Could the remote action have happened? | Planned proof |
|---|---|---|---|---|---|
| 1 | Slow reply to GET (submit) | 5 s read timeout; attempts capped by the 10 s deadline | API 504; page "no answer in time" | No: a GET changes nothing | Fault `DELAY`; log shows attempts |
| 2 | Slow reply to POST (approval) | 5 s read timeout; save UNKNOWN; no automatic retry | API 202 + UNKNOWN; page "awaiting confirmation" | Yes, it may finish later | Fault `DELAY`; action = UNKNOWN |
| 3 | National system offline | GET: up to 3 attempts in 10 s. POST: stay PENDING | GET: API 503, page "try later". POST: 202 + PENDING | No: connection never opened | Stop the program; log |
| 4 | Remote answers 5xx | GET: retried. POST: save UNKNOWN, no retry | GET: API 503/502/504. POST: 202 + UNKNOWN | GET no. POST: cannot be ruled out | Fault `ERROR_503`; attempt log |
| 5 | Invalid (broken) reply | GET: not retried, not saved. POST: UNKNOWN | GET: API 502. POST: 202 + UNKNOWN | GET no. POST: possibly yes | Fault `BROKEN_JSON` |
| 6 | Lost reply: certificate issued | UNKNOWN; Check / retry GETs first, finds it, CONFIRMED | 202 + UNKNOWN, then 200 + CONFIRMED | **Yes, it was done** | Fault `DROP_REPLY`; one certificate |
| 7 | Our DB fails in transaction 1 | Approval and ExternalAction roll back together; no POST | API 500; page "not approved, try again" | No: the POST was never sent | Test: force failure before commit |
| 8 | Our DB fails in transaction 2 | Transaction 1 stays; action keeps its open status | API 500, never "issued"; Check later | Yes, the POST was sent | Test: force the second save to fail |
| 9 | Our DB fails in a submit; files already on disk | Rows roll back, files don't; delete them, sweep orphans (proposal) | API 500; page "not submitted, try again" | No: only a GET was made | Test: forced failure; no row, no file |
| 10a | Two employees approve at once | `@Version`: one wins; one ExternalAction per request (UNIQUE) | Loser: API 409; page "already decided, reload" | No: only the winner sends | Concurrent approval test |
| 10b | Same POST sent twice | Same key: stored result returned; one per protocol number | Same answer; no second certificate | No second certificate | Same POST twice: 201, then 200 |
| 10c | Two Checks at once | `@Version`: one wins, the other is rejected | Loser: API 409 | Only one Check sends a POST | Concurrent Check test |
| 11 | Several app copies (theory) | State is in the shared DB; `@Version` claims an action | Same as with one copy | Without the claim, a double send is possible | Explained in the report (Scaling) |

**Reading the table** (the brief's questions):
- *Slow reply:* the read timeout is 5 s. For a POST our HTTP response is 202 once the approval is saved; the remote
  operation may have completed anyway (rows 2, 6).
- *5xx or offline:* a GET is retried, at most 3 attempts within the 10 s deadline, 0.5 s then 1 s apart, because it is safe. A POST is not retried
  automatically, only by Check / retry with the same key (rows 3-4).
- *DB failure:* in transaction 1 everything rolls back; after the POST only transaction 2 can roll back (rows 7-8). Why
  our transaction cannot cover the external service: 9.3.
- *Repeated request:* a second business action is prevented by `@Version`, the unique ExternalAction and the key (row 10).
- *Several copies:* the certificate and approval state stays in the shared DB; nothing about it lives in an app's memory.
  Local to a copy: only its HTTP client settings. Which instance claims an action is decided in the DB (row 11).

### 9.3 Why our rollback cannot undo the remote call

A rollback undoes only changes in **our** database. The national system is another program with its own data, reached over
HTTP, so our rollback cannot cancel a certificate it already issued. That is why we follow one order:
**save the intent** (transaction 1) → **call** (outside any transaction) → **save the result** (transaction 2) →
**check** (Check / retry) when the result is uncertain.

### 9.4 Logging

For every attempt we log: time, operation, protocol number, idempotency key, attempt number, HTTP status or error,
duration and resulting status. We **never** log the token or the `taxId` (the GET path contains it, so it is hidden in HTTP
traces too).

### 9.5 Limits

- **The mock loses its keys on restart.** Certificates and idempotency keys are in memory, so after a restart the
  guarantees of 8.3 no longer hold (the instructor's Lab 7 mock has the same limit). Fix: store certificates and keys in a
  database with UNIQUE constraints on the key and on the protocol number, and keep keys at least as long as the longest
  retry window.
- **An action nobody checks stays open.** A crash after transaction 1, or a lost reply nobody follows up, leaves PENDING
  or UNKNOWN until an employee presses Check / retry. An automatic recovery job (outbox / reconciliation) is a later
  extension.
- **A slow call keeps the page waiting:** up to 10 s for a submit, up to about 7 s for an approval (2 s connect + 5 s read).
- After 3 POSTs only a manual follow-up remains; and the timeouts are starting values, not yet measured.

## 10. Deployment and operation

*Status: first draft. "Now" = already on `main`; "planned" = for v1.0 (proposal).*

### 10.1 Programs and ports

| Program | Port | How it runs | Status |
|---|---|---|---|
| MyCityGov app (Spring Boot) | 8080 | a Java process, started with Maven (`mvnw spring-boot:run`) | now |
| PostgreSQL 17 | 5432 | Docker container `mycitygov-db`; data kept in the Docker volume `mycitygov-db-data` | now |
| National system (Spring Boot, folder `national-system/`) | 8081 | its own Java process with its own in-memory data | planned (section 8) |

Three separate programs that talk only over the network: the app reaches PostgreSQL with JDBC over TCP and the
national system with HTTP (REST/JSON). Figure X (D3, section 5.2) shows them and the path of one request.

### 10.2 How to run it

**Now** (README, "How to run"; needs Git, Java 21 and Docker Desktop):
1. Copy `.env.example` to `.env` and choose your own passwords in it.
2. `docker compose up -d` starts PostgreSQL. It is ready when its log says "ready to accept connections".
3. In `mycitygov/`, `mvnw spring-boot:run` starts the app. It is ready when its log says "Started MycitygovApplication".
4. http://localhost:8080/actuator/health shows `UP`, with `db` UP.

**Planned:**
- One `docker compose up` starts all three programs. The app and the national system run from their JAR
  (`mvnw package`, then `java -jar`), inside Compose or on their own.
- Demo data at startup: fake users for each role, departments and request types; no real personal data. Today there
  are only three demo users, kept in memory (section 7.1).

### 10.3 Settings and secrets

- Every setting comes from one `.env` file at the repo root. Docker Compose reads it, and so does the app
  (`spring.config.import` in `application.yaml`), so both sides use the same database name, user and password.
- `.env` is in `.gitignore`. The repo holds `.env.example`: the same names with placeholder values (`change-me`).
- Now: `DB_NAME`, `DB_USERNAME`, `DB_PASSWORD`, `DEMO_CITIZEN_PASSWORD`, `DEMO_EMPLOYEE_PASSWORD`,
  `DEMO_ADMIN_PASSWORD`.
- Planned: `JWT_SIGNING_KEY` (section 7.1), `NATIONAL_SYSTEM_BASE_URL` and `NATIONAL_SYSTEM_TOKEN` (section 8.3).

### 10.4 Health check

Spring Boot Actuator gives three health pages. They are open without login, so Docker or a monitoring tool can call
them.

| Page | What it checks | DOWN means |
|---|---|---|
| `/actuator/health/liveness` | only our own process | the app is stuck: restart it |
| `/actuator/health/readiness` | the app has finished starting, and PostgreSQL answers (`db`) | send no users to this copy for now (HTTP 503) |
| `/actuator/health` | all checks together, including `db` and free disk space | at least one check is DOWN |

Anyone sees UP or DOWN for each check (`show-components: always`); only an admin sees the details, such as the
database type or the disk path (`show-details: when-authorized` with `roles: ADMIN`). Tried by hand: with PostgreSQL stopped,
readiness turns DOWN and liveness stays UP; when PostgreSQL is back, readiness is UP again without restarting the app.

**What "UP" proves:** at that moment our process answers HTTP on port 8080, it got a working connection to
PostgreSQL, and the disk has space.
**What it does not prove:** that the national system works; that login, the pages or the business rules work; that
the app is fast; that it will still be UP a minute later. The national system is left out on purpose: if it is down,
MyCityGov must keep serving and show "waiting for confirmation" (section 8). In readiness, someone else's outage would
take our whole app offline.

### 10.5 Logs

- **Now:** each program writes to its own console (`docker compose logs postgres` for the database).
- **Planned:** one line per call to the national system (section 9.4). Never passwords, tokens or `taxId`.

## 11. Scaling
To be written in v1.0.

## 12. Evaluation and conclusions
To be written in v1.0.

## 13. AI and external-code declaration

This section is our team's AI-use list: every use of AI and every piece of outside code goes here, and the pull request
that brings it says so in one line.

**AI tools**

| Area | Tool | What it did | What the area lead did |
|---|---|---|---|
| 1 | Claude (Anthropic) | Sections 2, 3 and 6 of v0.1: wording, order of the paragraphs, the shape of the tables dit the draft text and editing; The list of request states (ASSIGNED, WAITING_FOR_CITIZEN, COMPLETED)	proposal only, not a decision; The rules of the document lifecycle: PDF, JPEG and PNG only, 10 MB per file, 5 files, one year retention	proposal; The R1 and D-1 argument: a locked counter row instead of a sequence, and why the numbering stays gap-free draft of the argument; The ERD: twelve tables, their columns, the constraint and index names	draft of the model; | checked the code sentence by sentence ;Entities (`User`, `CitizenRequest`, `Document`, `RequestComment`, `Appointment`), enums, repositories; Services με R1–R5 (`findByIdAndCitizenId`, `validateTransition`, `existsByServiceTypeAndSlotStart`, `findOverdue`) |
| 2 | ChatGPT (OpenAI) | Assisted with drafting, structuring and refining sections 3.2, 4.2, 5.1 and 7.1 of v0.1; helped design the permissions matrix, security requirements and JWT authentication plan; generated the editable system context (D1), session authentication and JWT authentication diagrams and their PNG versions. | Implemented Spring Security configuration, form-based authentication, role-based access control, session management and logout; created role-specific dashboards for citizens, employees and administrators; configured BCrypt password hashing and demo user authentication; added instructions for running the web application. Implemented the initial security and web interface functionality (PR #2 and PR #3). |
| 3 | Claude (Anthropic) | tutor and editor for the Area 3 design (business story, API contract, caller policy, use cases UC3 / UC9 / D-2, first failure table) and for sections 8 and 9, from the team's agreed facts; drafted the text and proposed the open choices marked "(proposal)" (paths and fields, status codes, token, timeouts and the 10 s limit, retries, the second guard, fault switches); generated the editable draw.io file of the ExternalAction state diagram (Figure X in 8.6) and the text under it |reviewed each choice, chose how "not registered" is said, confirmed the others; checked the design and the diagram against the team's agreed facts and can explain them |
| 4 | Claude (Anthropic) | created the design and style of this file to be easier to read ; help with designing D3 diagram ; explained the SLO , SLA , SLI logic and helped drafting it ; drafted the short notes in `docs/` and the team's role split ; drafted the explanation under the ExternalAction figure (section 8.6) ; constantly updating a common file which stores the decisions we make so that we do not overwrite them | created the skeleton (layered structure , dependencies) ; added database to health and readiness ; drafted the steps to run the application ; helped on creating the `.env` ; helped with some security gaps ; edited alltogether the `MyCity_Technical_Document.md`|

**Outside code**
- The project skeleton (`pom.xml`, Maven wrapper, main class, the first test) was generated by Spring Initializr.
- Libraries, all declared in `pom.xml`: Spring Boot starters (web, Thymeleaf, Data JPA, validation, security,
  Actuator) and the PostgreSQL JDBC driver. The database runs from the official `postgres:17` Docker image.
- Our structure and style follow the instructor's lab repositories (DS-Lab-OfficeHours-2627, DS-Lab-NOC).

