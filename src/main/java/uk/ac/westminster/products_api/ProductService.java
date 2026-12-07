package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private Long nextId = 1L;
    private final ProductRepository repository;
    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public Product getProductById(Long id){
        return repository.findById(id)
                .orElseThrow(()->new ProductNotFoundException(id));
    }

    public Product addProduct(Product product){
        return repository.save(product);
    }

    public void deleteProduct(Long id){

        getProductById(id);
        repository.delete(id);
    }

//    public List<Product> findByName(String name){
//        return products.
//                stream().
//                filter(p->
//                        p.getName()
//                        .contains(name))
//                .toList();
//    }
//
//    public List<String> getAllSummaries(){
//        List<String> summaries = new ArrayList<>();
//        for(Product p : products){
//            summaries.add(p.getSummary());
//        }
//        return summaries;
//    }
}
