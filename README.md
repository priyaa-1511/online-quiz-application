# Online Quiz Application

This is a simple online quiz application built with:

- Frontend: HTML, CSS, JavaScript
- Backend: Spring Boot (Java)
- Database: MySQL

## Project Structure

- `pom.xml` - Maven configuration for Spring Boot and MySQL dependencies
- `src/main/java/com/example/onlinequiz` - Java source code
- `src/main/resources/application.properties` - Spring Boot configuration
- `src/main/resources/static` - Static frontend pages and assets

## Setup Instructions

1. Install Java 17 and Maven.
2. Two easy ways to run the app locally:

- Quick demo (recommended, no database install): use the in-memory H2 profile.

	- Build (optional):
	```bash
	mvn clean package
	```
	- Run with H2 profile (PowerShell):
	```powershell
	$env:SPRING_PROFILES_ACTIVE="h2"
	mvn spring-boot:run
	```
	- Or run the jar with the profile:
	```bash
	java -jar target/online-quiz-0.0.1-SNAPSHOT.jar --spring.profiles.active=h2
	```
	- Access the UI: `http://localhost:8080`
	- H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:online_quiz_db`, user `SA`)

- Production-like (MySQL): install and run MySQL, create the database, then run the app.

	- Create DB and update credentials in `src/main/resources/application.properties`:

	```sql
	CREATE DATABASE online_quiz_db;
	```

	```properties
	spring.datasource.url=jdbc:mysql://localhost:3306/online_quiz_db?useSSL=false&serverTimezone=UTC
	spring.datasource.username=root
	spring.datasource.password=YOUR_PASSWORD
	spring.jpa.hibernate.ddl-auto=update
	```

	- Build and run:
	```bash
	mvn clean package
	mvn spring-boot:run
	```

	- Or run the jar:
	```bash
	java -jar target/online-quiz-0.0.1-SNAPSHOT.jar
	```

## How It Works

- `index.html` is the home page with login and register links.
- `register.html` lets users create a new account.
- `login.html` authenticates users and redirects to quiz instructions.
- `quiz_instructions.html` explains quiz rules and starts the quiz.
- `quiz.html` loads quiz questions from the backend and submits answers.
- `result.html` shows the score and gives options to retake or exit.
- `exit.html` is a simple exit page.

## Backend Endpoints

- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login a user
- `GET /api/quiz/questions` - Load quiz questions
- `POST /api/quiz/submit` - Submit answers and receive score

## Notes

- The user passwords are stored in plaintext for demo purposes only. Do not use this approach in production.
- The quiz questions are hard-coded in the backend and returned by the `/api/quiz/questions` endpoint.
