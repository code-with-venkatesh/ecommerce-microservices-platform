E-Commerce Microservices Platform

A scalable, cloud-native e-commerce backend built with Spring Boot, Spring Cloud, Apache Kafka, Redis, and MySQL, deployed on AWS Elastic Beanstalk. Designed around distributed microservices principles, the platform handles authentication, product discovery, multi-gateway payments, and asynchronous event-driven notifications.

Project Structure




Key Features

• Service Discovery (ServiceDiscovery): Centralized service registration and dynamic routing using Spring Cloud Netflix Eureka for seamless inter-service communication.
• Authentication & Authorization (UserAuthService): Secure user signup, login, session/token validation, and role-based access control (RBAC) across services, publishing user events to Apache Kafka.
• Product Catalog & Discovery (ProductCatalogService): High-performance product and category management featuring dynamic sorting, filtering, and pagination, backed by Redis caching and MySQL persistence to reduce database load.
• Multi-Gateway Payment Integration: Flexible checkout workflows supporting both Razorpay and Stripe payment gateways.
• Event-Driven Notification Service (NotificationService): Asynchronous welcome emails and alert delivery powered by Apache Kafka, enabling reliable, high-throughput messaging across microservices.
• Cloud Deployment & Observability: Deployed on AWS Elastic Beanstalk with Amazon RDS (MySQL) for managed persistence and AWS CloudWatch for centralized logging and monitoring.

Tech Stack


Category	Technologies
Backend & Microservices
Java, Spring Boot, Spring Cloud (Eureka), Hibernate / Spring Data JPA
Databases & Caching
MySQL, Amazon RDS, Redis
Messaging & Streaming
Apache Kafka
Payment Gateways
Razorpay, Stripe
Cloud & DevOps
AWS Elastic Beanstalk, AWS CloudWatch
Testing
JUnit, Spring Boot Test (MockMvc)

Tech StackExport to Sheets

Architecture Overview


Getting Started


Prerequisites

• Java 17+
• Maven 3.8+
• MySQL 8+
• Redis
• Apache Kafka

Local Setup

1. Clone the repository:bash
   git clone https://github.com/code-with-venkatesh/ecommerce-microservices-platform.git
   cd ecommerce-microservices-platform
   Use code with caution.
2. Start Service Discovery first:bash
   cd ServiceDiscovery
   ./mvnw spring-boot:run
   Use code with caution.
3. Configure & run the remaining microservices:
   Update database, Redis, and Kafka credentials in each service's src/main/resources/application.properties (UserAuthService, ProductCatalogService, and NotificationService), then run each service:bash
   ./mvnw spring-boot:run
   Use code with caution.
4. Run unit and integration tests (inside any service directory):bash
   ./mvnw test
   Use code with caution.

Author

Venkatesh
GitHub: @code-with-venkatesh