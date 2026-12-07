package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    public InMemoryProductRepository(){
        save(new DigitalProduct(nextId++,"Clean Code (E- Book)",
                29.99, "/downloads/clean-code.pdf",4.2));
        save(new PhysicalProduct(nextId++,"White Mouse",
                204.99, 2.7,"5cm x 3cm x 1.9cm"));
    }

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;
    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product save(Product product) {
        if(product.getId()==null){
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}

