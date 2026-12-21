# Day 03 – Spring Core and REST Service Skeleton

## What I Learned

- Today I learned about Spring Boot and how you can use it to build a backend.
- I got the basic idea of IoC and Spring beans. I know that Spring creates the objects and looks after them.
- I learned about constructor injection and how you can pass one class object into another class via its constructor.
- I get why we have the various layers (Controller, Service, Repository) rather than just writing everything in one place.
- I learned about DTOs and how we can use different classes to receive data from the user and then send the data back to the user.
- I also learned how application.properties is used to configure our Spring Boot application.

## What I Implemented

- Created a Spring Boot project to manage customer details.
- Created various packages for Controller, Service, Repository, Model and DTO.
- Worked on the customer CRUD (create, read, update, delete) operations whereby we can add a new customer, view a customer's details, update a customer and delete a customer.
- Used an ArrayList to hold the customer data. We're not using any database for this.
- Added validation for customer name and email so that users can't submit blank or invalid details.
- Connected up the Controller to the Service and the Service to the Repository via constructor injection.
- Added HTTP status codes to indicate whether an operation was successful or whether an error had occurred.
- Created OpenAPI spec for the Customer API.
- Configured Swagger UI so that we can open up the API documentation and play with the endpoints.

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/customers` | To get all customer details |
| GET | `/customers/{id}` | To get a customer using their ID |
| POST | `/customers` | To add a new customer |
| PUT | `/customers/{id}` | To update customer details |
| DELETE | `/customers/{id}` | To delete a customer |

## Testing

- Having finished the implementation I just ran `mvn clean test` to check that all was well.
- Checked that I could add a customer and get the customer details.
- Tested the update and delete operations.
- Also checked what happens when I supply invalid customer details.
- Tried the API with a customer ID that doesn't exist.
- All the tests passed with no failures.

## What I Understood

- While doing this task I've now got a good understanding of how the Controller, the Service and the Repository work together when you send a request to an API.
- I was initially learning about dependency injection in a purely theoretical sense. Only after I'd actually gone and implemented it did I get a real feel for how Spring goes about wiring up the classes that it needs.
- I now understand why we use DTOs rather than just sending our model object in every API response.
- I also got a feel for how a real backend project's REST APIS are structured.
- Overall this exercise has helped me get a bit more comfortable with Spring Boot and its basic architecture.

## Self-Quiz

1. What is the Controller's use in our project?
2. Why are we using constructor injection rather than manually creating the objects?
3. What's the difference between a CustomerRequest and a CustomerResponse?
4. What HTTP method are we using to update the customer details?
5. Where are we storing the customer data in this project?
