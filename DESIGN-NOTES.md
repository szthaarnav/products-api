The repository pattern improves modularity by separating storage from business logic: `ProductService.java` depends on the `ProductRepository` interface, while `InMemoryProductRepository.java` contains the in-memory storage implementation.

Constructor injection improves testability because `ProductService` can now be created in a unit test with `new ProductService(fakeRepository)`, allowing the repository to be replaced with a test or mock implementation without starting Spring.

If the application moves from in-memory storage to a database, only the `InMemoryProductRepository` implementation would need to be replaced by a database repository; `ProductService.java`, `ProductController.java`, and their repository method calls would remain unchanged because they depend on the `ProductRepository` interface.
