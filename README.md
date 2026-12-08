# VOS College Integration
Java 21 / Spring Boot 3.5.8. Local mock VOS Gov; no real data.

1. Open pom.xml in IntelliJ, load Maven, run CollegeIntegrationApplication.
2. Swagger: http://localhost:8080/swagger-ui/index.html
3. GET /api/v1/students/1 and /api/v2/students/1; GET /api/v1/students/99 (404), /api/v1/students/0 (400).
4. PowerShell: `Invoke-RestMethod -Method Post http://localhost:8080/mock-gov/availability/false` then GET student (503). Restore with `/true`; circuit may remain open for 30 seconds.
5. `./mvnw.cmd test` (Windows).
6. Export actual contracts while app runs: `Invoke-WebRequest http://localhost:8080/v3/api-docs/v1 -OutFile docs/openapi-v1.json`; repeat for v2.
7. Git add, commit, push to your repository.

Mock endpoints are for demonstration only, not production. Tests and generated contracts must be verified locally.
