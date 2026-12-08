package com.example.product.Models.Services.Impl;

import com.example.product.Exception.HttpNotFoundException;
import com.example.product.Models.DTO.Rep.ProductRep;
import com.example.product.Models.DTO.Res.ProductRes;
import com.example.product.Models.Entities.Product;
import com.example.product.Models.Respositories.ProductRespository;
import com.example.product.Models.Services.ProductServices;
import com.example.product.Models.wrapper.ProductMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServicesImpl implements ProductServices {
    private final ProductRespository productRepository;
    private final ProductMapper productMapper;

    // 1. Lấy danh sách sản phẩm
    @Override
    public List<ProductRes> findAll() {
        List<Product> products = productRepository.findAll();
        return productMapper.toResponseList(products);
    }

    // 2. Lấy chi tiết sản phẩm theo ID
    @Override
    public ProductRes findById(Long id) {
        Product product = productRepository
                .findById(id)
                .orElseThrow(() -> new HttpNotFoundException("Product not found with id: " + id));
        return productMapper.toResponse(product);
    }

    // 3. Thêm mới sản phẩm
    @Override
    public ProductRes save(ProductRep req) {
        Product product = productMapper.toEntity(req);
        Product savedProduct = productRepository.save(product);
        return productMapper.toResponse(savedProduct);
    }
}
