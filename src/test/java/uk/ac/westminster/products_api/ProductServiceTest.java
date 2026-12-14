package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

    @Test
    void shouldReturnAllProducts(){
        //Arrange
        when(repository.findAll()).
                thenReturn(List.of(ebook, monitor));

        //Act
        List<Product> result = service.getAllProducts();

        //Assert
        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
        assertEquals("Monitor", result.get(1).getName());
    }

    @Test
    void shouldReturnProductById(){
        //Arrange
        when(repository.findById(1L)).
                thenReturn(Optional.of(ebook));

        //Act
        Product result = service.getProductById(1L);
        //Assert
        assertEquals("E-book", result.getName());
        assertEquals(9.99, result.getPrice(), 0.001);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        // Arrange
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(
                ProductNotFoundException.class,
                () -> service.getProductById(99L)
        );
    }

    //Activity 3
    @Test
    void shouldSaveNewProduct(){
        Product notes = new DigitalProduct(null,"Course notes", 4.99, "/dl/2", 1.1);
        when(repository.save(notes)).thenReturn(notes);
        Product result = service.addProduct(notes);
        verify(repository).save(notes);
        assertEquals("Course notes", result.getName());
    }

    @Test
    void shouldNotDeleteWhenProductMissing(){
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class,
                () -> service.deleteProduct(99L));
        verify(repository, never()).delete(any());
    }

    @Test
    void shouldDeleteProductWhenFound(){
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        service.deleteProduct(1L);

        verify(repository).delete(1L);
    }
}