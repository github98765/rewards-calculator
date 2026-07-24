# Reward Points Calculator API

A Spring Boot REST API that calculates reward points for customers based on their monthly transactions.

## Technology Stack

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- H2 Database
- Maven
- Lombok
- Spring Validation
- OpenAPI (Swagger)
- JUnit 5
- Mockito

---

## Reward Calculation

The reward points are calculated based on the following rules:

| Transaction Amount | Reward Points |
|--------------------|--------------|
| $0 - $50 | 0 Points |
| $51 - $100 | 1 Point for every dollar spent over $50 |
| Above $100 | 2 Points for every dollar spent over $100 + 50 Points |

### Examples

| Amount | Reward Points |
|---------|---------------|
| 40 | 0 |
| 75 | 25 |
| 100 | 50 |
| 120 | 90 |
| 150 | 150 |
| 200 | 250 |

---

## Features

- Layered Architecture
- REST APIs
- Reward Calculation
- Monthly Reward Summary
- Total Reward Summary
- H2 In-Memory Database
- Global Exception Handling
- Request Validation
- Swagger Documentation
- Unit Testing using JUnit 5 and Mockito
- Logging using SLF4J

---

## API Endpoints

### Get Rewards for All Customers

```
GET /api/rewards
```

### Get Rewards by Customer Id

```
GET /api/rewards/{customerId}
```

Example

```
GET /api/rewards/1
```

---

### Get Rewards by Date Range

```
GET /api/rewards/date-range?startDate=2026-01-01&endDate=2026-07-31
```

---

### Get Rewards by Customer ID and Date Range

```
GET /api/rewards/{customerId}/date-range?startDate=2026-01-01&endDate=2026-07-31
```

---

## Sample Response

```json
{
    "customerId": 1,
    "customerName": "Customer1",
    "mobileNumber": "9000000001",
    "monthlyRewards": {
        "January": 0,
        "February": 25,
        "March": 90,
        "May": 210,
        "July": 350
    },
    "totalRewards": 675
}
```

---

## Error Response

```json
{
    "timestamp": "2026-07-23T18:10:24",
    "status": 404,
    "error": "Resource Not Found",
    "message": "Customer Id 198 not found"
}
```

---

## Running the Application

Clone the repository

```bash
git clone https://github.com/github98765/rewards-calculator.git
```

Navigate to the project

```bash
cd rewards-calculator
```

Run the application

```bash
mvn spring-boot:run
```

Application starts on

```
http://localhost:8080
```

---

## Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

---

## H2 Database

```
http://localhost:8080/h2-console
```

Connection Details

| Property | Value |
|----------|-------|
| JDBC URL | jdbc:h2:mem:rewardscalculatordb |
| Username | sa |
| Password | *(leave blank)* |

---

## Testing

Run all unit tests

```bash
mvn test
```

---

## Logging

The application uses SLF4J with Logback.

Example log

```
INFO  RewardsController : START :: calling getRewardPointsReportByCustomerId(), customerId=1

INFO  RewardsServiceImpl : START :: calling getRewardPointsByCustomerId()

INFO  RewardsServiceImpl : END :: getRewardPointsByCustomerId()

INFO  RewardsController : END :: getRewardPointsReportByCustomerId(), customerId=1
```

---


## Author

**Salahuddin Khan**