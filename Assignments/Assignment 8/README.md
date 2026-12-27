# Assignment 8 – Backend Testing and Code Quality

## Objective

Implement backend testing and evaluate code quality
for a Student Grade Calculator REST API.

## Technologies Used

- Java 21
- Spring Boot
- JUnit 5
- Mockito
- MockMvc
- JaCoCo
- PMD
- Maven

## Grade Calculation

| Marks | Grade |
|---|---|
| 0-49 | FAIL |
| 50-74 | PASS |
| 75-100 | DISTINCTION |

## API Endpoint

GET /api/students/{id}/grade

## Testing Implemented

- JUnit 5 unit testing
- Parameterized boundary testing
- Mockito repository mocking
- Service behavior verification
- MockMvc integration testing

## Results

- Total tests: 13
- Passed: 13
- Failed: 0
- Line coverage: 93.55%
- Branch coverage: 100%
- PMD violations reported: 0

