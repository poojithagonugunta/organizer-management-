## Project Overview:

1.The Organizer Management System is a Spring Boot backend application designed to manage organizers for events or organizations.
2.It allows users to create new organizers, fetch organizer details by ID, and search for organizers using queries with pagination support.
3.The system uses a layered architecture with controllers, services, repositories, DTOs, and helpers, along with a global exception handler and logging for maintainability and traceability.

## API overview
**The project provides three APIs to manage organizers:**

1.Create Organizer – To add a new organizer.

2.Get Organizer by ID – To fetch details of a specific organizer using their unique organizer code.

3.Search Organizers – To search organizers by name or email with pagination support.

## Create organizer
**Endpoint: POST /api/organizers**
**Purpose: Adds a new organizer to the system.**
**Request Example:**
{
  "name": "spandana Organizer",
  "email": "spandana@example.com",
  "phone": "9123453255",
  "businessType": "Technology"
}
**Validations Performed:**
Name: Must not be null or empty.

Email: Must not be null, empty, or already exist in the system.

Phone: Must not be null or empty, must contain only numbers, and must be 10 digits.

Business Type: Optional, can be null.

Possible HTTP Responses:

**201 Created: Organizer successfully created.**
{
  "organizerCode": "ORG00006",
  "name": "spandana Organizer",
  "email": "spandana@example.com",
  "phone": "9123453255",
  "status": "ACTIVE",
  "businessType": "Technology",
  "createdAt": "2025-11-26T13:15:10.123456",
  "message": "Organizer created successfully"
}


**400 Bad Request: Request validation fails (missing or invalid fields).**
{
  "errorCode": "400",
  "errorMessage": "Organizer name is missing, Organizer email is missing, Organizer phone is missing."
}

**409 Conflict: Email already exists in the system.**
{
  "errorCode": "409",
  "errorMessage": "Organizer email already exists."
}
**Exception Handling:**
All validation errors and conflicts are handled using a Global Exception Handler.

Custom exceptions like OrganizerException provide structured error responses with errorCode and errorMessage.

Any unexpected errors are handled with a generic response returning 500 Internal Server Error.
## get organizer
**Endpoint: GET /api/organizers/{id}**
**Purpose: Fetches details of a specific organizer using their unique organizer code.**
**Request Example: GET /api/organizers/ORG00006**

**Validations Performed:**
The id (organizer code) must exist in the system.
If the id is missing or does not match any organizer, an exception is thrown.
**Possible HTTP Responses:**

**200 OK: Organizer exists and details are returned.**

{
  "organizerCode": "ORG00006",
  "name": "spandana Organizer",
  "email": "spandana@example.com",
  "phone": "9123453255",
  "status": "ACTIVE",
  "businessType": "Technology",
  "createdAt": "2025-11-26T13:15:10.123456"
}


**404 Not Found: Organizer with the given ID does not exist.**
{
  "errorCode": "404",
  "errorMessage": "Organizer with the given organizer id not found ."
}
**Exception Handling:**
OrganizerException is thrown when the organizer code does not exist.

The Global Exception Handler captures this and returns a structured response with errorCode and errorMessage.

Any unexpected errors are handled with a generic 500 Internal Server Error response.

## 3. Search Organizers API

**Endpoint: GET /api/organizers/search?q={query}&page={page}&size={size}**
or
**Endpoint: GET /api/organizers/search?q={query}**

**Purpose: Returns a list of organizers whose name or email matches the search query. Supports pagination.**

**Request Example:**
GET /api/organizers/search?q=O&page=0&size=10

**Endpoint: GET /api/organizers/search?q={query}&page={page}&size={size}**
q (required) – Search query (matches organizer name or email).
page (optional, default 0) – Page number for pagination.
size (optional, default 10) – Number of records per page.

**Validations Performed:**
q must not be null, empty, or blank.

**Possible HTTP Responses:**

**200 OK: Returns a list of organizers matching the search query.**

[
    {
        "organizerCode": "ORG00001",
        "name": "Poojitha Organizer",
        "email": "poojitha@example.com",
        "phone": "9876543210",
        "status": "ACTIVE",
        "createdAt": "2025-11-26T09:39:42.947864"
    },
    {
        "organizerCode": "ORG00002",
        "name": "jahnavi Organizer",
        "email": "jahnavi@example.com",
        "phone": "9123456450",
        "status": "ACTIVE",
        "createdAt": "2025-11-26T09:40:31.72453"
    }
    
]


**400 Bad Request: Search query parameter q is missing or empty.**

{
  "errorCode": "400",
  "errorMessage": "Search query is invalid."
}


**Exception Handling:**
OrganizerException is thrown when the search query is invalid. 
The Global Exception Handler handles these exceptions and returns structured error responses. 
Any unexpected errors result in a 500 Internal Server Error response with a generic message. 

## External features added
**Layered Architecture Used:**
The project follows a standard layered architecture for better separation of concerns and maintainability:
**Controller Layer:**
Handles incoming HTTP requests and maps them to service calls.
Responsible for returning structured responses to the client.
**Example: OrganizerController handles create, fetch, and search APIs.**

**Service Layer:**
Contains the business logic of the application.
Validates requests, calls helper classes, maps DTOs to entities, and persists data using the repository.
**Example: OrganizerServiceImpl handles organizer creation, fetching, and searching.**

**Helper/Validator Layer:**
OrganizerRequestValidator ensures input data meets business rules.
CreateOrganizerHelper builds DTOs and prepares data for persistence.

**Repository Layer:**
Uses Spring Data JPA to interact with the MySQL database.

**Example: OrganizerRepository performs CRUD operations and custom search queries.**

**DTOs and Response Objects:**
DTOs decouple internal entities from API responses.
OrganizerDto is used inside service layer; OrganizerResponse is returned to clients.

**Exception Handling Layer:
**
GlobalExceptionalHandler handles all exceptions in a centralized manner.

Custom exceptions like OrganizerException provide structured error responses.

**Unit Testing Performed:**

Unit tests were written mainly for the Service Layer using JUnit and Mockito.

Verified scenarios include:

Successful creation of an organizer.

Fetching an organizer by ID (existing and non-existing cases).

Searching organizers with valid and invalid queries.

Handling exceptions like duplicate email, invalid phone, or missing fields.

Tests ensure that the service logic is correct independently of the controller and repository layers.

**Documentation Added:**

Class-level and method-level documentation is provided using concise comments.

Each service method describes its purpose, input parameters, and output.

Controller methods include a brief description of the API, HTTP method, and endpoint.

Global exception handler methods are documented to explain which exceptions they handle and the structure of returned errors.

This documentation improves readability, maintainability, and onboarding for new developers.

