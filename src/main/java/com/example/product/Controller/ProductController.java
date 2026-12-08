package com.example.product.Controller;

import com.example.product.Models.DTO.Rep.ProductRep;
import com.example.product.Models.DTO.Res.ProductRes;
import com.example.product.Models.Services.ProductServices;
import com.example.product.Models.wrapper.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductServices productServices;
    // 1. Lấy danh sách sản phẩm
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductRes>>>
    getAllProducts() {
        List<ProductRes> products = productServices.findAll();
        return ResponseEntity.ok(
                new ApiResponse<>(products, 200, "Products retrieved successfully"));
    }
    // 2. Lấy sản phẩm theo ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductRes>>
    getProductById(@PathVariable("id") Long id) {
        ProductRes product = productServices.findById(id);
        return ResponseEntity.ok(
                new ApiResponse<>(product, 200, "Product retrieved successfully"));
    }

    // 3. Thêm sản phẩm mới
    @PostMapping
    public ResponseEntity<ApiResponse<ProductRes>>
    createProduct(@Valid @RequestBody ProductRep req) {
        ProductRes createdProduct = productServices.save(req);
        return ResponseEntity.status(201).body(
                new ApiResponse<>(createdProduct, 201, "Product created successfully"));
    }
}
