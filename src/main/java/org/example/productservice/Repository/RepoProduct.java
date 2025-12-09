package org.example.productservice.Repository;

import org.example.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoProduct extends JpaRepository<Product,Long> {
}
