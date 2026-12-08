package com.example.product.Models.Respositories;

import com.example.product.Models.Entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRespository extends JpaRepository<Product, Long> {
}
