# Women Safety Emergency Alert System

A Spring Boot web application for women’s safety. Users can create an account, manage emergency contacts, start journey/location tracking, and share their location with trusted contacts.

## Technology stack
- Java 21
- Spring Boot 3.5.8 and Maven
- JSP, HTML, CSS and JavaScript
- Spring Security with JWT
- Spring Data JPA / Hibernate
- MySQL
- Embedded Tomcat (executable WAR)

## Project structure
```text
Women-Safety-Emergency-Alert-System/
├── src/main/java/com/sbproject/safejourney/
│   ├── config/          # Application configuration
│   ├── controller/      # Web and REST controllers
│   ├── dto/             # Request and response objects
│   ├── entities/        # JPA database entities
│   ├── Exception/       # Custom exceptions and error handling
│   ├── repo/            # Spring Data repositories
│   ├── security/        # JWT and Spring Security
│   ├── service/         # Business logic and email service
│   └── WomenSafetyEmergencyAlertSystemApplication.java
├── src/main/resources/
│   ├── application.properties
│   └── static/          # CSS and JavaScript
├── src/main/webapp/WEB-INF/views/  # JSP pages
├── src/test/java/      # Tests
├── pom.xml
└── mvnw / mvnw.cmd
```

## Requirements
1. JDK 21
2. MySQL Server

Maven Wrapper scripts are included, so a separate Maven installation is not required.

## Database configuration
The existing database configuration has been retained in `src/main/resources/application.properties`:
- Database: `safejourney`
- MySQL username: `root`
- MySQL password: `5104`

The application uses `createDatabaseIfNotExist=true`, so the database is created automatically if the MySQL account has permission. You do not need to edit the username or password. If your local MySQL server uses different credentials, the connection will fail; this project intentionally preserves the credentials supplied in your original project.

## Run from STS / Eclipse
1. Extract the ZIP file.
2. Open STS/Eclipse and choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `Women-Safety-Emergency-Alert-System` folder.
4. Ensure the project uses JDK 21.
5. Start your local MySQL server.
6. Run `WomenSafetyEmergencyAlertSystemApplication.java` as **Java Application**, or run the Maven Wrapper command below.

### Run from Windows
```bat
mvnw.cmd spring-boot:run
```

### Build executable WAR
```bat
mvnw.cmd clean package
java -jar target\women-safety-emergency-alert-system.war
```

Open: http://localhost:9797/

## Main pages
- `/` or `/login` – Sign in
- `/register` – Create account
- `/dashboard` – User dashboard
- `/track/{trackingToken}` – Shared location page

Browser location access requires user permission and works on localhost or HTTPS.

## Email alerts
Email sending uses the existing Spring Mail configuration. Configure the sender email and app password using `MAIL_USERNAME` and `MAIL_PASSWORD` environment variables; these are separate from your MySQL credentials.
