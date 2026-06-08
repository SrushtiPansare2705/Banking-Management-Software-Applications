# Banking Management Software Application

## Overview
Banking Management Software Application is a web-based banking system developed using Java, Spring Boot, Hibernate, MySQL, and Thymeleaf. The application enables efficient management of banks and customers through a secure and user-friendly interface.

## Technologies Used
- Java
- Spring Boot
- Hibernate / JPA
- MySQL
- Thymeleaf
- HTML
- CSS

## Features
- Secure login authentication
- Role-based authorization
- CRUD operations for banks and customers
- MySQL database integration using JPA/Hibernate
- Responsive frontend pages using Thymeleaf, HTML, and CSS

## Prerequisites
- JDK 17+
- MySQL Server
- Maven
- IDE (IntelliJ IDEA / Eclipse / VS Code)

## Database Configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Installation

1. Clone the repository
2. Configure MySQL database
3. Update application.properties
4. Run:

```bash
mvn clean install
mvn spring-boot:run
```

5. Open:
http://localhost:8080

## Modules

### Authentication
- Login
- Role-based access control

### Bank Management
- Add Bank
- Update Bank
- View Bank
- Delete Bank

### Customer Management
- Add Customer
- Update Customer
- View Customer
- Delete Customer

## Key Highlights
- Developed using Spring Boot and Hibernate.
- Implemented secure authentication and authorization.
- Integrated MySQL database using JPA/Hibernate.
- Designed responsive UI using Thymeleaf, HTML, and CSS.
- Supports complete CRUD operations.

## Future Enhancements
- Fund Transfer Module
- Transaction History
- Email Notifications
- REST API Support

## Author
Srushti Pansare
