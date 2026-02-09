# Address Book Management System

A RESTful Address Book Management System built using Spring Boot.  
This application provides CRUD operations to manage contact details with a clean and scalable layered architecture.

---

## Features

- Create, read, update, and delete address book entries
- DTO-based request and response handling
- Layered architecture (Controller, Service, Repository)
- Global exception handling
- Logging using SLF4J
- Spring Data JPA integration
- PostgreSQL database support

---

## Tech Stack

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Lombok
- Maven

---

## Project Structure

```aiignore
AddressBookAppDevelopement
├── src/main/java/com/gevernova/AddressBookAppDevelopement
│ ├── controllers
│ │ └── AddressBookController.java
│ ├── dto
│ │ └── AddressBookDTO.java
│ ├── entity
│ │ └── AddressBook.java
│ ├── exceptions
│ │ ├── GlobalException.java
│ │ └── IdNotFound.java
│ ├── repository
│ │ └── AddressBookRepository.java
│ ├── service
│ │ ├── AddressBookService.java
│ │ └── AddressBookServiceIMP.java
│ └── AddressBookApplication.java
├── src/main/resources
│ └── application.properties
├── pom.xml
└── README.md
```


---

## Prerequisites

- Java 17 or higher
- Maven
- PostgreSQL
- Git

---

## Database Configuration

Create database in PostgreSQL:

```sql
CREATE DATABASE address_book;
```

## Update application.properties:
```aiignore
spring.application.name=AddressBookAppDevelopement

spring.datasource.url=jdbc:postgresql://localhost:5432/address_book
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true

```

## Running the Application

### Clone the repository:

```aiignore
git clone <your-repository-url>
cd AddressBookAppDevelopement
```

## API Endpoints
### Address Book

- POST /api/addresses

- GET /api/addresses

- GET /api/addresses/{id}

- PUT /api/addresses/{id}

- DELETE /api/addresses/{id}

## Sample Request

### Create Address Entry

POST /api/addresses

```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "9876543210",
  "city": "Bangalore",
  "state": "Karnataka"
}
```

## Error Handling

- Custom exception for ID not found

- Global exception handler using @ControllerAdvice

- Proper HTTP status codes returned

## Logging

- SLF4J used for application logging

- Logs important operations such as:

- Create address

- Update address

- Fetch address(es)

- Delete address