# Layer audit

A : Pass. ProductController does not reference ProductRepository and all requests go through ProductService.

B : Pass. ProductService does not use HTTP classes such as ResponseEntity or HttpStatus.

C : Pass. ProductController contains no business rules and delegates operations to ProductService.

D : Pass. ProductService throws ProductNotFoundException, while GlobalExceptionHandler converts it into a 404 Not Found response.

E : Pass. ProductService depends on the ProductRepository interface rather than InMemoryProductRepository.

F : Pass. Dependencies are provided through constructors and there is no field injection.

G : Fixed. Removed the unused mutable nextId field from ProductService. Spring service fields now contain only final collaborators.

## Architecture rationale

### 1. Name the architecture
The `uk.ac.westminster.products_api` project is split into three layers. `ProductController` deals with HTTP requests, `@Operation` docs, and status codes (`200`, `201`, `204`). `ProductService` handles the business rules and throws `ProductNotFoundException`, which `GlobalExceptionHandler` turns into a `404 Not Found`. `InMemoryProductRepository` stores the data behind the `ProductRepository` interface.

### 2. Justify it with a quality
Constructor injection and the Repository pattern keep coupling low. `ProductService` takes a `ProductRepository` in its constructor instead of creating `InMemoryProductRepository` directly. Cohesion stays high because each class has one job, and because Spring beans are singletons, they only hold `final` collaborators with no per-request state.

### 3. Show the evidence
The layer audit above passes all seven checks after I removed an unused `nextId` field from `ProductService`. The `POST /products` sequence diagram (`docs/diagrams/post-sequence.drawio.png`) and class diagram (`docs/diagrams/class-diagram.drawio.png`) show requests move through every layer without skipping one. `ProductServiceTest.java` tests the service with a Mockito mock without starting Spring, and `docs/images/swagger-summaries.png` documents the endpoints.

### 4. State the trade-off
Data is stored in a `HashMap` inside `InMemoryProductRepository` to keep the project focused on OOP. The downside is that everything disappears on restart, and the app cannot scale across multiple instances. Switching to a real database would mean writing one new `ProductRepository` class while leaving `ProductService` and `ProductController` untouched.


## Still to do
1. Add a `@WebMvcTest` class (`ProductControllerTest.java`) to cover controller endpoints and reach 15+ tests for T10b - by 2026-12-23.
2. Write the sustainability, ethics, and AI-use notes after Lecture 10 - by 2026-12-26.