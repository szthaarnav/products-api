package uk.ac.westminster.products_api.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product notes =
                new DigitalProduct(
                        null,
                        "Course notes",
                        4.99,
                        "/dl/2",
                        1.1
                );

        Product saved = repository.save(notes);

        assertNotNull(saved.getId());

        assertSame(
                notes,
                repository.findById(saved.getId()).orElseThrow()
        );
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        Optional<Product> result = repository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        Product notes =
                new DigitalProduct(
                        null,
                        "Course notes",
                        4.99,
                        "/dl/2",
                        1.1
                );

        Product saved = repository.save(notes);
        Long savedId = saved.getId();

        assertTrue(repository.findById(savedId).isPresent());

        repository.delete(savedId);

        assertTrue(repository.findById(savedId).isEmpty());
    }

    @Test
    void shouldReturnAllSavedProducts() {
        List<Product> products = repository.findAll();

        assertEquals(2, products.size());
        assertTrue(
                products.stream()
                        .anyMatch(product ->
                                product.getName().equals("Clean Code (E- Book)")
                        )
        );
        assertTrue(
                products.stream()
                        .anyMatch(product ->
                                product.getName().equals("White Mouse")
                        )
        );
    }
}
