package dev.igorgmassi.springapi.repository;

import dev.igorgmassi.springapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {


}
