# Food Waste Management System

A Spring Boot application that helps reduce food waste by connecting food providers (event hosts, NGOs, restaurants, etc.) with people who can reserve and claim surplus food before it expires.

---

# Tech Stack

- Java 21
- Spring Boot 3.5.x
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- MySQL
- Maven
- Lombok
- Jakarta Validation

---

# Features Implemented

## User Management

- Register new users
- User roles
  - USER
  - NGO
  - EVENT_HOST
- Email uniqueness validation
- Phone number uniqueness validation
- Request validation using Jakarta Bean Validation
- Custom exception handling
- Global exception handling
- User profile endpoints (Get & Update)

---

## Food Listing

- Create food listings
- Food type support
  - VEG
  - NON_VEG
- Food availability status
  - AVAILABLE
  - RESERVED
  - CLAIMED
  - EXPIRED
- Expiry time management
- Automatically associates the authenticated user as the food listing owner
- Pagination & Sorting support
- Search & Filtering capabilities
- Nearby Food Listings (Location-Based Search)

---

## Food Reservation (Claim)

- Reserve available food
- Verify user existence
- Verify food existence
- Validate requested quantity
- Prevent overbooking
- Automatically reduce available quantity
- Automatically reserve the entire listing when quantity becomes zero
- Reservation confirmation endpoint
- Reservation status tracking
  - RESERVED
  - CLAIMED
  - CANCELLED
- Claim ownership authorization
- Expiration validation
- Cancellation + quantity restoration
- View claims by role (Host/User)

---

## Automatic Reservation Expiry

- Scheduler checks expired reservations every 2 minutes
- Automatically cancels expired reservations
- Restores reserved quantity
- Makes food available again
- Batch updates using `saveAll()`

---

## Role-Based Role Requests

- Users can request role upgrades (USER → NGO or EVENT_HOST)
- View their own role requests
- Admin can view all pending role requests
- Admin can approve or reject role requests with optional rejection reason

---

## Concurrency Handling (Race Condition Prevention)

While implementing the reservation module, a race condition was intentionally reproduced where two users could reserve the same food simultaneously.

Three different concurrency control strategies were implemented and tested:

- Pessimistic Locking
- Optimistic Locking
- Atomic SQL Update

The final production implementation uses Atomic SQL Update, where availability validation, quantity deduction, and status update are performed as a single database operation, preventing race conditions.

---

## Validation & Exception Handling

- Jakarta Bean Validation
- Global Exception Handler
- Custom Exceptions
- Clean API error responses

## Authentication & Authorization

- User Registration
- User Login
- Stateless JWT Authentication
- Custom UserDetails implementation
- Password Encryption using BCryptPasswordEncoder
- Custom JWT Authentication Filter
- AuthenticationManager & DaoAuthenticationProvider
- SecurityContext-based user identification
- Ownership validation using authenticated user
- AuthenticationEntryPoint for Unauthorized Requests (401)
- Custom AccessDeniedHandler for Forbidden Requests (403)
- Token Validation
- Invalid Token Handling
- Expired Token Handling
- Refresh Token Support
- Logout Endpoint

## Role-Based Access Control

Role-based authorization using Spring Security.

Examples:

- Only authenticated users can access protected APIs.
- Food listing owners can update or delete only their own listings.
- Only EVENT_HOST can create food listings.
- Only ADMIN can approve or reject role requests.
- Unauthorized access returns proper HTTP status codes.

---

# API Endpoints

## Authentication Endpoints

### Register User
```http
POST /auth/register
```

Request body:
```json
{
  "name": "username",
  "email": "username@gmail.com",
  "password": "Test@123",
  "phone": "9459578392"
}
```

Supported roles: `USER`, `NGO`, `EVENT_HOST`

---

### Login User
```http
POST /auth/login
```

Request body:
```json
{
  "email": "username@gmail.com",
  "password": "Test@123"
}
```

---

### Refresh Token
```http
POST /auth/refresh
```

Authentication: Bearer Token

---

### Logout
```http
POST /auth/logout
```

Authentication: Bearer Token

---

## User Endpoints

### Get Current User Profile
```http
GET /users/me
```

Authentication: Bearer Token

---

### Update Current User Profile
```http
PUT /users/me
```

Authentication: Bearer Token

Request body:
```json
{
  "name": "updated name",
  "email": "newemail@gmail.com",
  "phone": "9876543210"
}
```

---

## Food Listing Endpoints

### Create Food Listing
```http
POST /food-listings
```

Authentication: Bearer Token

Request body:
```json
{
  "foodName": "Biryani",
  "foodType": "NON_VEG",
  "quantity": 20,
  "cost": 160,
  "city": "Lucknow",
  "latitude": 89.385,
  "longitude": 56.486,
  "expiryTime": "2026-10-20T09:00:00"
}
```

---

### Get All Food Listings
```http
GET /food-listings?page=0&size=10&sort=createdAt
```

Authentication: Bearer Token

Query parameters:
- `page`
- `size`
- `sort`

---

### Get Food Listing By ID
```http
GET /food-listings/{id}
```

Example:
```http
GET /food-listings/d8caaaf5-c398-41bb-a532-fdbc59198906
```

---

### Update Food Listing
```http
PUT /food-listings/{id}
```

Authentication: Bearer Token (only owner)

Request body:
```json
{
  "foodName": "Chai pani",
  "foodType": "VEG",
  "quantity": 100,
  "cost": 5,
  "city": "Hyderabad",
  "latitude": 17.385,
  "longitude": 78.486,
  "expiryTime": "2026-10-20T22:00:00"
}
```

---

### Delete Food Listing
```http
DELETE /food-listings/{id}
```

Authentication: Bearer Token (only owner)

---

## Food Claim Endpoints

### Claim Food
```http
POST /food-claims
```

Authentication: Bearer Token

Request body:
```json
{
  "foodId": "2447b307-b473-46ba-9496-efbf28a5f98a",
  "quantity": 10
}
```

---

### Confirm Food Claim
```http
POST /food-claims/{id}/confirm
```

Authentication: Bearer Token

Example:
```http
POST /food-claims/eb192331-d0ce-49cf-8475-7f9a7489ba50/confirm
```

---

### Get My Food Claims
```http
GET /food-claims/my
```

Authentication: Bearer Token

---

### Get Host's Food Claims
```http
GET /food-claims/host
```

Authentication: Bearer Token

---

### Get Claim By ID
```http
GET /food-claims/{id}
```

Authentication: Bearer Token

---

### Cancel Food Claim
```http
PUT /food-claims/{id}/cancel
```

Authentication: Bearer Token

---

## Role Request Endpoints

### Request a Role Upgrade
```http
POST /role-requests
```

Authentication: Bearer Token

Request body:
```json
{
  "requestedRole": "EVENT_HOST"
}
```

---

### Get My Role Requests
```http
GET /role-requests/me
```

Authentication: Bearer Token

---

## Admin Endpoints

### Get Pending Role Requests
```http
GET /admin/role-requests/pending
```

Authentication: Bearer Token (Admin only)

---

### Approve Role Request
```http
POST /admin/role-requests/{id}/approve
```

Authentication: Bearer Token (Admin only)

---

### Reject Role Request
```http
POST /admin/role-requests/{id}/reject
```

Authentication: Bearer Token (Admin only)

Request body:
```json
{
  "rejectionReason": "Unable to verify the NGO details provided. Details are not matching with the provided document."
}
```

---

## Common HTTP Responses

| Code | Meaning |
| ---- | ------- |
| 200 | Success |
| 201 | Created |
| 400 | Validation Failed |
| 401 | Unauthorized (Missing/Invalid JWT) |
| 403 | Forbidden (Insufficient Permissions) |
| 404 | Resource Not Found |
| 409 | Conflict |
| 500 | Internal Server Error |

---

# Project Structure

```text
src/main/java/com/food
├── controller              HTTP endpoints
├── service                 Business logic
├── repository              JPA repositories
├── entity                  JPA entities
├── dto
│   ├── request            Request DTOs
│   └── response           Response DTOs
├── security               JWT and security configuration
├── configuration          Application configuration
├── exception              Custom exceptions and GlobalExceptionHandler
├── scheduler              Automatic reservation expiry scheduler
├── enums                  Role and status enums
├── specification          Search/filter logic
└── FoodApplication.java   Application entry point
```

---

## Application Flow

### Authentication Flow

```text
Client -> JWT -> Security Filter Chain -> JWT Auth Filter -> Validate JWT -> Load User Details -> SecurityContext -> Controller
```

### Food Listing & Claim Flow

```text
Authenticated User -> Create Food Listing -> Food Saved -> User Claims Food -> Atomic SQL Reservation
-> Status = RESERVED -> User Confirms Claim -> Status = CLAIMED
-> Or Reservation Expires -> Scheduler Cancels -> Quantity Restored -> Status = AVAILABLE
```

### Role Upgrade Flow

```text
User -> Create Role Request -> PENDING -> Admin Approves/Rejects -> User Role Updated or Rejected
```

---

# Repository Branches

This repository includes separate branches demonstrating different concurrency control strategies:

| Branch | Description |
| ------ | ----------- |
| `main` | Production implementation using Atomic SQL Update |
| `atomic-sql-update` | Atomic SQL-based reservation |
| `optimistic-locking` | Optimistic locking using `@Version` |
| `pessimistic-locking` | Database row locking using `PESSIMISTIC_WRITE` |

---

# Current Status

## Version

**v0.6**

## Completed

- User Registration
- User Login
- JWT Authentication
- Refresh Token Support
- Logout Endpoint
- Role-Based Authorization
- Food Listing CRUD
- Ownership Validation
- Food Reservation Module
- Reservation Confirmation
- Automatic Reservation Expiry Scheduler
- Race Condition Handling
- User Profile APIs
- DTO Validation
- Pagination & Sorting
- Search & Filtering
- Nearby Food Listings
- Global Exception Handling
- MySQL Integration
- Role Request System
- Admin Role Management

---

# Upcoming Features

- Email Notifications
- Image Upload (Cloudinary/S3)
- Admin Dashboard APIs
- Docker & Docker Compose
- Unit Testing (JUnit + Mockito)
- Integration Testing
- Swagger/OpenAPI Documentation

---

# Future Improvements

- Replace UUID references with JPA Relationships (`@ManyToOne`)
- Optimize Scheduler to avoid N+1 queries
- Add Database Indexes
- Batch Processing for Large Data Sets
- Event-driven Reservation Expiry
- Production Logging
- Monitoring & Metrics
- Rate Limiting

---

# Learning Goals

This project is being built to gain hands-on experience with:

- Spring Boot
- Spring Security
- JWT Authentication
- REST API Design
- Spring Data JPA
- MySQL
- Exception Handling
- Clean Architecture
- Backend Best Practices
- Concurrency Control
- Role-Based Access Control
