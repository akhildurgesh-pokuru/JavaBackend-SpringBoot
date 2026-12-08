# JavaBackend-SpringBoot

# Java Web Development using Spring Boot

## Overview

This project demonstrates the fundamentals of Java Web Development using
Spring Boot. It covers REST APIs, user authentication, user registration,
regular expressions, HTTP request handling, embedded Tomcat and Nginx
reverse proxy configuration.

The project implements multiple use cases to understand backend development
and communication between a client and a server.

## Technologies Used

- Java 17
- Spring Boot
- Spring MVC
- Maven
- Embedded Apache Tomcat
- Nginx
- Regular Expressions (Regex)
- HTML and JavaScript
- JSON
- Postman

## Project Structure

```text
userregistration/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/example/userregistration/
        │   ├── UserRegistrationApplication.java
        │   ├── controller/
        │   │   ├── HelloController.java
        │   │   ├── LoginController.java
        │   │   ├── NameController.java
        │   │   ├── PasswordController.java
        │   │   ├── RegistrationController.java
        │   │   └── RequestController.java
        │   └── model/
        │       ├── LoginRequest.java
        │       └── User.java
        └── resources/
            ├── application.properties
            └── static/
                └── login.html
```

## Use Cases

### UC 1: Create a Simple REST API

Create a simple Spring Boot REST controller that accepts HTTP GET
requests and returns a welcome message.

**Concepts Covered:**

- @RestController
- @GetMapping
- Embedded Tomcat
- HTTP GET requests
- Request and response handling

**Endpoint:**

GET /hello

**Expected Output:**

```text
This is my first Spring Boot application
```

---

### UC 2: Login with Predefined User Credentials

Create a login API that accepts a username and password from the client
and validates them against predefined credentials.

**Concepts Covered:**

- @PostMapping
- @RequestBody
- POJO classes
- JSON deserialization
- ResponseEntity
- HTTP status codes

**Endpoint:**

POST /login

**Request Body:**

```json
{
    "username": "admin",
    "password": "Admin@123"
}
```

**Expected Output:**

```text
Login Successful
```

**HTTP Responses:**

- 200 OK - Valid credentials
- 401 Unauthorized - Invalid credentials

A simple HTML login page is also implemented to communicate with
the backend using the JavaScript Fetch API.

---

### UC 3: User Name Validation

Create a REST API to validate the user's name using Java Regex.

**Validation Rules:**

- Name must start with a capital letter.
- Name must contain a minimum of three characters.
- Name must contain only English alphabetic characters.

**Regular Expression:**

```java
"^[A-Z][a-zA-Z]{2,}$"
```

**Concepts Covered:**

- Pattern
- Matcher
- matches()
- @RequestParam
- Regular expressions

**Endpoint:**

GET /validate/name?name=Ravi

**Test Cases:**

| Input | Expected Result |
|-------|-----------------|
| Ravi | Valid |
| Abhiram | Valid |
| ravi | Invalid |
| Ra | Invalid |
| Ravi123 | Invalid |

---

### UC 4: Password Validation

Create a REST API to validate a password using regular expressions.

**Validation Rules:**

1. Password must contain at least eight characters.
2. Password must contain at least one uppercase letter.
3. Password must contain at least one numeric digit.
4. Password must contain exactly one special character.
5. Whitespace characters are not allowed.

**Regular Expressions:**

```java
String rule1 = "\\S{8,}";
String rule2 = ".*[A-Z].*";
String rule3 = ".*[0-9].*";
String rule4 = "[a-zA-Z0-9]*[^a-zA-Z0-9\\s][a-zA-Z0-9]*";
```

**Concepts Covered:**

- Pattern.matches()
- Regular expressions
- Password validation
- Conditional statements
- HTTP POST requests

**Endpoint:**

POST /validate/password

**Content-Type:** text/plain

**Test Cases:**

| Password | Expected Result |
|----------|-----------------|
| Admin@123 | Valid |
| admin@123 | Invalid |
| Admin@abc | Invalid |
| Admin1234 | Invalid |
| Admin@@123 | Invalid |
| Adm@123 | Invalid |

---

### UC 5: User Registration System

Create a user registration REST API that accepts user information
in JSON format and validates every field before accepting the
registration request.

**Fields:**

- First Name
- Last Name
- Email Address
- Mobile Number
- Password

**Validation Rules:**

- First and last names must start with a capital letter and contain
  at least three alphabetic characters.
- Email must follow a basic valid email format.
- Mobile number must contain ten digits and start with 6, 7, 8 or 9.
- Password must satisfy all the password validation rules.

**Concepts Covered:**

- POJO classes
- Encapsulation
- JSON request handling
- Regular expressions
- Field validation
- Reusable methods
- ResponseEntity

**Endpoint:**

POST /register

**Request Body:**

```json
{
    "firstName": "Sai",
    "lastName": "Boppana",
    "email": "sai@example.com",
    "phone": "9876543210",
    "password": "Admin@123"
}
```

**Expected Output:**

```text
Registration Details Validated Successfully
```

**HTTP Responses:**

- 200 OK - All registration details are valid.
- 400 Bad Request - One or more fields are invalid.

---

### UC 6: HTTP Request Handling

Implement multiple REST APIs to understand different ways of
receiving information from an HTTP request.

#### 6.1 Query Parameters

Accept values from query parameters using @RequestParam.

**Endpoint:**

GET /api/greet?name=Ravi&age=22

**Output:**

```text
Hello Ravi, Age: 22
```

#### 6.2 Path Variables

Accept values directly from the URL using @PathVariable.

**Endpoint:**

GET /api/user/101

**Output:**

```text
User ID: 101
```

#### 6.3 Request Headers

Read HTTP header information using @RequestHeader.

**Endpoint:**

GET /api/header

**Example Output:**

```text
User Agent: PostmanRuntime
```

#### 6.4 Request Body

Accept JSON data using @RequestBody.

**Endpoint:**

POST /api/body

**Request Body:**

```json
{
    "name": "Ravi",
    "age": 22
}
```

**Output:**

```text
Received Name: Ravi, Age: 22
```

#### 6.5 JSON Response

Return a Java Map as a JSON response using Spring Boot's
automatic serialization.

**Endpoint:**

GET /api/details

**Expected Response:**

```json
{
    "name": "Ravi",
    "age": 22,
    "department": "IT"
}
```

---

## Nginx Web Server

Nginx is an open-source web server used for serving static web pages,
reverse proxying and load balancing.

In this project, Nginx can act as a reverse proxy that forwards
incoming client requests to the Spring Boot backend.

### Architecture

```text
Client / Browser
        |
        v
Nginx Server (Port 8081)
        |
        v
Spring Boot Application (Port 8080)
        |
        v
REST Controller
        |
        v
HTTP Response
```

### Nginx Reverse Proxy Configuration

Add the following server block inside the existing http block
in nginx.conf:

```nginx
server {
    listen 8081;
    server_name localhost;

    location / {
        proxy_pass http://127.0.0.1:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

### Nginx Commands

```bash
nginx -v
nginx
nginx -t
nginx -s reload
nginx -s stop
```

---

## Important Spring Boot Annotations

| Annotation | Description |
|------------|-------------|
| @SpringBootApplication | Configures and starts the Spring Boot application |
| @RestController | Creates a REST controller |
| @RequestMapping | Defines a common URL mapping |
| @GetMapping | Handles HTTP GET requests |
| @PostMapping | Handles HTTP POST requests |
| @PutMapping | Handles HTTP PUT requests |
| @DeleteMapping | Handles HTTP DELETE requests |
| @PatchMapping | Handles partial update requests |
| @RequestParam | Reads query parameters |
| @PathVariable | Reads values from the URL path |
| @RequestBody | Reads and converts request body data |
| @RequestHeader | Reads HTTP request headers |

## Traditional Servlet vs Spring Boot

| Traditional Servlet | Spring Boot |
|---------------------|-------------|
| @WebServlet | @RestController with request mappings |
| doGet() | @GetMapping |
| doPost() | @PostMapping |
| doPut() | @PutMapping |
| doDelete() | @DeleteMapping |
| request.getParameter() | @RequestParam |
| request.getHeader() | @RequestHeader |
| response.getWriter() | Return value from controller |
| External Tomcat commonly used | Embedded Tomcat |
| WAR deployment commonly used | Executable JAR |
| Manual JSON conversion | Automatic JSON conversion |

## HTTP Methods

| Method | Description |
|--------|-------------|
| GET | Retrieve data |
| POST | Submit or create data |
| PUT | Replace or update existing data |
| PATCH | Partially update existing data |
| DELETE | Delete existing data |

## HTTP Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 | OK |
| 201 | Created |
| 204 | No Content |
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 405 | Method Not Allowed |
| 500 | Internal Server Error |

## API Endpoints Summary

| Use Case | Method | Endpoint |
|----------|--------|----------|
| UC 1 | GET | /hello |
| UC 2 | POST | /login |
| UC 2 | GET | /login.html |
| UC 3 | GET | /validate/name |
| UC 4 | POST | /validate/password |
| UC 5 | POST | /register |
| UC 6 | GET | /api/greet |
| UC 6 | GET | /api/user/{id} |
| UC 6 | GET | /api/header |
| UC 6 | POST | /api/body |
| UC 6 | GET | /api/details |

## How to Run the Application

1. Install Java 17 or a compatible Java version.
2. Install Maven or use the Maven Wrapper.
3. Open the project in IntelliJ IDEA.
4. Download the required Maven dependencies.
5. Run UserRegistrationApplication.java.
6. Open Postman or a web browser.
7. Test the REST API endpoints.

Alternatively, run the following command from the project directory:

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## Learning Outcomes

After completing this project, the following concepts are understood:

- Java web application architecture.
- Working of web servers and web containers.
- REST API development using Spring Boot.
- HTTP request and response handling.
- Embedded Apache Tomcat configuration.
- JSON serialization and deserialization.
- User authentication and registration validation.
- Regular expressions using Java Regex API.
- Nginx reverse proxy configuration.
- Testing REST APIs using Postman.
- Spring Boot annotations and HTTP status codes.

## Future Enhancements

- Integrate a MySQL database.
- Implement Spring Data JPA and Hibernate.
- Implement CRUD operations.
- Integrate Spring Security.
- Implement password hashing using BCrypt.
- Implement JWT-based authentication.
- Add global exception handling.
- Implement layered architecture using Controller, Service
  and Repository classes.
- Add JUnit and Mockito test cases.

## Limitations

This project is developed for educational purposes. Login credentials
are predefined, and user registration currently performs validation
without storing user details in a database. Production applications
require proper authentication, authorization and secure password storage.

## Conclusion

This project provides a practical understanding of Java Web Development
using Spring Boot. By implementing multiple use cases involving REST APIs,
authentication, registration, regular expressions and HTTP request
handling, it establishes a strong foundation for developing scalable
and secure backend applications.