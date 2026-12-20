package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Get all products",
                description = "Returns every product in the catalogue.")
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @Operation(summary = "Get a product by ID",
            description = "Returns one product. Responds 404 Not found" + " if no product has this id.")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);

    }
    @Operation(summary = "Add a Digital Product",
            description = "Creates and saves a new digital product. " +
                    "Returns the created product after it has been added.")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product){
        return productService.addProduct(product);
    }

    @Operation(summary = "Delete a product by ID",
            description = "Deletes the product with the specified ID. Returns 204 No Content when successful, " +
                    "or 404 Not Found if the product does not exist.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

//    @GetMapping("/products/search")
//    public List<Product> search(@RequestParam String name){
//        return productService.findByName(name);
//    }
//
//    @GetMapping("/products/summaries")
//    public List<String>getSummaries(){
//        return productService.getAllSummaries();
//    }
}

