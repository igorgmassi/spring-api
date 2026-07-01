package dev.igorgmassi.springapi.models;

import dev.igorgmassi.springapi.model.Product;
import dev.igorgmassi.springapi.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("products")
public class ProductController {

    private ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping
    public Product save(@RequestBody Product product){
        System.out.println("Product received "+ product);
        String id = UUID.randomUUID().toString();
        product.setId(id);
        productRepository.save(product);

        return product;
    }

    @GetMapping("{id}")
    public Product getProduct(@PathVariable("id") String id){
        return productRepository.getReferenceById(id);
    }

    @DeleteMapping("{id}")
    public void delete (@PathVariable("id") String id){
        productRepository.deleteById(id);
    }

    @PutMapping("{id}")
    public void update(@PathVariable("id") String id,
                          @RequestBody Product product){
        product.setId(id);
        productRepository.save(product);

    }

    @GetMapping
    public List<Product> getByName (@RequestParam("name") String name){
        return productRepository.findByName(name);
    }
}
