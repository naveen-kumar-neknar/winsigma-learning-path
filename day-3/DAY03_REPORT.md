# Day 03: Spring Core and REST Service Skeleton

## Training objectives

Build a small Spring Boot REST API and practise Spring beans, constructor injection, layered packages, DTOs and HTTP status codes.

## Concepts learned

- Spring creates and connects classes marked as beans.
- Constructor injection makes each class's dependencies clear.
- A controller handles HTTP requests, a service contains the work, and a repository stores data.
- Request DTOs carry input, while response DTOs control the data returned by the API.
- Bean Validation checks customer input before it reaches the service.

## Project architecture

The application uses the controller-service-repository pattern. The repository keeps customers in a Java list, so data lasts only while the application is running.

## Package structure

- `com.example.customerapi` starts the application.
- `controller` contains the REST endpoints.
- `service` contains customer operations and maps models to response DTOs.
- `repository` stores and finds customers in memory.
- `model` contains the Customer object.
- `dto` contains the request and response objects.

## API endpoints

| Method | Path | Result |
|---|---|---|
| GET | `/customers` | Returns all customers (200) |
| GET | `/customers/{id}` | Returns one customer (200), or not found (404) |
| POST | `/customers` | Creates a customer (201), or rejects invalid input (400) |
| PUT | `/customers/{id}` | Updates a customer (200), or returns 400/404 |
| DELETE | `/customers/{id}` | Deletes a customer (204), or returns not found (404) |

Customer input needs a non-blank name and a non-blank valid email address. Swagger UI is available at `/swagger-ui.html` while the application is running. The OpenAPI YAML file is `openapi.yaml` in the Day 03 project folder.

## Dependency injection

The controller receives `CustomerService` in its constructor. The service receives `CustomerRepository` in its constructor. Spring detects these classes through `@RestController`, `@Service` and `@Repository` and supplies the dependencies.

## DTOs

`CustomerRequest` accepts the name and email and checks them with Bean Validation. `CustomerResponse` returns the generated ID with the name and email. The internal Customer model is not used as the HTTP response.

## Testing results

`mvn clean test` completed successfully: 3 tests ran, with 0 failures and 0 errors. The integration tests cover the CRUD flow, missing customer responses and invalid input.

## Challenges and solutions

The API already had the basic CRUD flow. The remaining work was adding input validation, documenting the validation errors and checking missing-customer behavior in tests.

## Learning outcomes

I practised how a request moves from the controller to the service and repository, how constructor injection connects Spring beans, and how to return simple HTTP results for successful and invalid requests.

## Self-quiz

1. What job does the controller do in this project?
2. Why does the service receive its repository through a constructor?
3. What is the difference between `CustomerRequest` and `CustomerResponse`?
4. Which HTTP status is returned when a new customer is created?
5. What happens to the in-memory customer data when the application stops?
