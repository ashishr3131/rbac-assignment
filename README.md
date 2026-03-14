# RBAC Authentication System (Spring Boot + JWT)

This is a simple Role-Based Access Control (RBAC) authentication system built using Spring Boot.
The application allows users to register, login, and access APIs based on their roles (USER or ADMIN).

Authentication is implemented using JWT tokens, and API documentation is available through Swagger.

## Technologies Used

* Java
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA
* postgresql db
* Maven
* Swagger (OpenAPI)
* React (Frontend)

## Features

* User registration and login
* JWT based authentication
* Role based authorization (USER / ADMIN)
* Protected APIs
* Public APIs
* Swagger API documentation
* Simple React frontend

## Project Structure

Backend (Spring Boot)

config – Security configuration
controller – API controllers
entity – Database entities
repository – JPA repositories
service – Business logic
security – JWT authentication and filters
dto – Request and response objects

Frontend (React)

Login page
API calls to backend
Stores JWT token for authenticated requests

## How Authentication Works

1. User logs in with username and password.
2. Spring Security authenticates the user.
3. If credentials are valid, a JWT token is generated.
4. The token is returned to the client.
5. The client sends the token in the Authorization header for every request.
6. A JWT filter validates the token before allowing access to protected APIs.

## Running the Project

Clone the repository

```
git clone <repository-url>
```

Go to backend folder and run the application

```
mvn spring-boot:run
```

Backend will start at

```
http://localhost:8080
```

## Swagger API Documentation

After running the application, open Swagger UI in the browser

```
http://localhost:8080/swagger-ui/index.html
```

Swagger provides a simple interface to view and test all APIs.

## Example API Endpoints

Public APIs

GET /api/public/hello

Authentication APIs

POST /api/auth/register
POST /api/auth/login

User APIs

GET /api/user/profile

Admin APIs

GET /api/admin/users

## Author

