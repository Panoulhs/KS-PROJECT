# Project structure

```
KS-PROJECT/
├── docs/                    team notes
├── docker-compose.yaml      PostgreSQL box: docker compose up -d (see DATABASE.md)
├── .env.example             settings template: copy it to .env
├── .env                     your real settings (not in Git)
├── .gitignore               keeps .env out of Git
├── mycitygov/               the app
│   ├── pom.xml              versions + dependencies (see DEPENDENCIES.md)
│   ├── mvnw, mvnw.cmd       Maven launcher: mvnw.cmd spring-boot:run
│   ├── .mvn/                which Maven version the launcher uses
│   ├── .gitignore           what Git never saves
│   ├── .gitattributes       line endings, so mvnw works on every laptop
│   ├── src/main/java/gr/hua/dit/mycitygov/
│   │   └── MycitygovApplication.java     starts the app
│   ├── src/main/resources/
│   │   ├── application.yaml settings; database values come from .env
│   │   ├── templates/       HTML pages
│   │   └── static/          CSS, images, JS
│   ├── src/test/java/...    tests: mvnw.cmd test
│   └── target/              build output (not in Git)
└── later: national-system/ (fake national system)
```

Git doesn't save empty folders.

## Packages to come (like the lab)
```
gr/hua/dit/mycitygov/
├── config/            settings classes
├── core/model/        tables (entities)
├── core/repository/   database access
├── core/service/      use cases + business rules
├── core/port/         calls to outside systems
├── web/rest/          REST API (JSON)
└── web/ui/            web pages
```
Flow: web → service → repository / port.

## Never commit
`target/` · `.idea/` · `.vscode/` · `.env` · `.github/modernize/` · `HELP.md`

