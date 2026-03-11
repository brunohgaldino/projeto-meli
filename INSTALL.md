# Install & Run (Essential)

Prerequisites:
- Java 21+
- Maven 3.6+

Steps:
1. Open a terminal in the project folder
2. Build and run:

```powershell
mvn clean package
mvn spring-boot:run
```

Verify API at: `http://localhost:8080`

H2 Console: `http://localhost:8080/h2-console` (JDBC: `jdbc:h2:mem:testdb`, user `sa`, empty password)

Run tests:

```powershell
mvn test
```

Common fixes:
- `mvn` not found: configure MAVEN_HOME and PATH
- Java not found: install JDK 21 and set JAVA_HOME
- Port 8080 in use: change `server.port` in `application.yml`
