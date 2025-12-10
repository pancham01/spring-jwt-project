Spring Boot 3.3 + JWT example
=============================

How to run:

1. mvn clean package
2. mvn spring-boot:run

Login (Postman):
POST http://localhost:8080/auth/login
Body (JSON):
{ "username": "admin", "password": "admin123" }

Copy the returned token and call secured endpoint:
GET http://localhost:8080/hello
Header:
Authorization: Bearer <token>

H2 Console:
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
