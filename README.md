# Ingredient Project Request Platform

A simplified backend platform that connects ingredient suppliers with
CPG buyers.\
Buyers can browse a catalog, filter products, create sample request
projects, and submit them.

------------------------------------------------------------------------

# How to Run the Project

## Prerequisites

-   Java 17+
-   Maven 3.9+

------------------------------------------------------------------------

## Start the Application

``` bash
mvn clean install
mvn spring-boot:run
```

Application runs at:
http://localhost:8080

------------------------------------------------------------------------

## H2 Database Console

http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:testdb

Username: sa

Password: (blank)

------------------------------------------------------------------------

# Demo Mode (Single Call End-to-End Workflow)

POST /test/demo

This endpoint will:

-   Ingest products from resources/data/products.json
-   Demonstrate search
-   Create a project
-   Add product(s)
-   Submit the project
-   Return full workflow output

------------------------------------------------------------------------

# API Overview

## Product Catalog

GET /api/v1/products

Supported filters:

-   category
-   form
-   process
-   certifications
-   q (name/global search)

Example: /api/v1/products?category=Fruits&process=Freeze-Dried&q=strawberry

------------------------------------------------------------------------

## 📁 Project Workflow

### Create Project

POST /api/v1/projects

Body:

{ "name": "New Project", "requesterId": "6cf90026-b43e-4bb5-83fe-82804cc89706" }

------------------------------------------------------------------------

### Add Product

POST /api/v1/projects/{projectId}/products/{productId}

------------------------------------------------------------------------

### Remove Product

DELETE /api/v1/projects/{projectId}/products/{productId}

------------------------------------------------------------------------

### Submit Project

POST /api/v1/projects/{projectId}/submit

Transition: DRAFT → SUBMITTED

------------------------------------------------------------------------

# Key Design Decisions & Trade-offs

## Relational Database (H2 / JPA)

-   Strong relational integrity
-   ACID transactions for workflow
-   Structured filtering

Trade-off: Not horizontally scalable by default.

------------------------------------------------------------------------

## Product to Supplier ManyToOne relationship

Simplified model for time constraints.

Future improvement: ManyToMany relationship between these

------------------------------------------------------------------------

## Specification Pattern

Used for dynamic filtering and extensibility.

------------------------------------------------------------------------

## Factory + Strategy Pattern (ProductParser)

Separates ingestion logic from domain model. 

ProductParser can be extended for different ingestion source, e.g. CsvData, PdfData etc

------------------------------------------------------------------------

## Synchronous Submission

Kept synchronous for clarity and strong consistency.

Trade-off: blocking operations, but should be ok considering current scale

------------------------------------------------------------------------

# What I Would Do With More Time

-   data ingestion in batches
-   handling for different type/source of ingestion and parsing
-   pagination/sorting
-   caching maybe for certifications
-   improve DB calls in JsonDataParser
-   quantity support for product and sample request
-   many to many mapping between product and supplier
-   search query optimization using multiselect or entitygraph
-   auditing
-   sample request async processing using messaging queues
-   notifications to requester and supplier
-   separation of product catalog service and project request service
-   authentication/authorization for requester and supplier
-   validations, comments, logging and unit tests are skipped due to time constraint

------------------------------------------------------------------------
