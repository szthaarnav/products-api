DigitalProductTest covers valid and invalid prices together with discount rates of 0.00, 0.10, 0.20, -0.01 and 0.21, while ProductServiceTest covers successful and failure paths for retrieving, saving and deleting products and InMemoryProductRepositoryTest checks saving, searching, listing and deleting products.

The repository is mocked in ProductServiceTest so that ProductService is tested independently from storage, meaning that a failing service test identifies a problem in the service behaviour rather than in the repository implementation.

The coverage report showed 100% line coverage for ProductService, although coverage only confirms that the code ran and does not prove that every behaviour was fully checked.
