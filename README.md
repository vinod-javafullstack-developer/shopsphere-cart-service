# ShopSphere - Cart Service

## Project Overview

Cart Service is a microservice of the ShopSphere e-commerce application responsible for managing customer shopping carts.

It handles cart items and quantities and supports the shopping workflow before order placement and payment.

## Technology Stack

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL
- REST APIs
- Spring Cloud Eureka
- Spring Cloud API Gateway
- Maven
- Git and GitHub

## Key Features

- Customer shopping cart management
- Add products to cart
- Update product quantities
- Remove products from cart
- Retrieve cart details
- Integration with Order Service
- Service registration and discovery
- API Gateway integration

## Application Workflow

1. Customer browses products.
2. Customer selects a product.
3. Product is added to the shopping cart.
4. Customer reviews cart details.
5. Cart information is used during order placement.
6. Customer proceeds with payment.

## Project Structure

- Controller - Handles REST API requests.
- Service - Implements business logic.
- Repository - Handles database operations.
- Entity - Represents database entities.
- DTO - Transfers data between application layers.

## Getting Started

### Prerequisites

- Java 17
- MySQL
- Maven
- Eureka Server
- IntelliJ IDEA or Eclipse

### Clone Repository

```bash
git clone https://github.com/vinod-javafullstack-developer/shopsphere-cart-service.git
```

### Configuration

Configure the MySQL database and Eureka Server connection in application.properties.

Use environment variables for sensitive credentials.

### Run Application

```bash
mvn spring-boot:run
```

## Related Microservices

- [Product Service](https://github.com/vinod-javafullstack-developer/shopsphere-product-service)
- [Order Service](https://github.com/vinod-javafullstack-developer/shopsphere-order-service)
- [Payment Service](https://github.com/vinod-javafullstack-developer/shopsphere-payment-service)
- [Auth Service](https://github.com/vinod-javafullstack-developer/shopsphere-auth-service)
- [User Service](https://github.com/vinod-javafullstack-developer/shopsphere-user-service)
- [API Gateway](https://github.com/vinod-javafullstack-developer/shopsphere-api-gateway)

## Author

Vinod Kumar Saroj

Java Full Stack Developer

## Project Purpose

This project demonstrates shopping cart management, REST API development, database integration, layered architecture, and microservices communication using Spring Boot.
