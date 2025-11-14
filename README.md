# ContactBook REST API

A Spring Boot project to manage contacts using CRUD operations.  
Supports **DTOs, validation**, and **global exception handling**.

---

## Features
- Add, get, update, delete contacts
- Input validation using `@NotBlank`, `@Email`, `@Size`
- Global exception handling for 404 and validation errors

---

## API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| GET    | /api/contacts | Get all contacts |
| GET    | /api/contacts/{id} | Get contact by ID |
| POST   | /api/contacts | Create new contact |
| PUT    | /api/contacts/{id} | Update contact |
| DELETE | /api/contacts/{id} | Delete contact |

---

## Example Postman Requests

### 1. Create Contact (POST)
POST http://localhost:8080/api/contacts

Body → raw → JSON:
{
"name": "Ayesha",
"email": "ayesha@gmail.com
",
"phone": "9876543210",
"address": "Hyderabad"
}


### 2. Get All Contacts (GET)


GET http://localhost:8080/api/contacts


### 3. Get Contact by ID (GET)


GET http://localhost:8080/api/contacts/1


### 4. Update Contact (PUT)


PUT http://localhost:8080/api/contacts/1

Body → raw → JSON:
{
"name": "Ayesha Khan",
"email": "ayesha@gmail.com
",
"phone": "9876543210",
"address": "Hyderabad"
}


### 5. Delete Contact (DELETE)


DELETE http://localhost:8080/api/contacts/1


---

## Prerequisites
- Java 17+
- Maven
- MySQL
- Postman (for testing APIs)

---

## Running the Project

1. Set up MySQL database:

```sql
CREATE DATABASE contact_book;


Configure application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/contact_book
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080


Run the application:

mvn spring-boot:run


API is available at:

http://localhost:8080/api/contacts
