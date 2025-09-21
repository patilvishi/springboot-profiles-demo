
## Spring Boot Profiles & Environment-Specific Beans

## Overview
	Separate configurations for Dev, QA, and Prod using profiles.

## ??? Project Structure
	src/main/java/com/example/profiles
	+-- ProfilesApplication.java
	+-- controller/ProfileController.java
	+-- service
	+-- MessageService.java
	+-- impl
	+-- DevMessageService.java
	+-- ProdMessageService.java
	resources
	+-- application.properties
	+-- application-dev.properties
	+-- application-prod.properties


## Key Concepts
- `spring.profiles.active`
- `@Profile` for conditional beans
- Environment-specific property files

## Run Locally
```bash
# default dev
mvn spring-boot:run
# or prod
mvn spring-boot:run -Dspring-boot.run.profiles=prod


## Test

	http://localhost:8080/profile/service
	http://localhost:8080/profile/property
