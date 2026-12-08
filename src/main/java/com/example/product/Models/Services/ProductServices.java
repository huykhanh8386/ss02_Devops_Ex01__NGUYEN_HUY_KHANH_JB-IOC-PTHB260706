package com.example.product.Models.Services;

import com.example.product.Models.DTO.Rep.ProductRep;
import com.example.product.Models.DTO.Res.ProductRes;

import java.util.List;

public interface ProductServices {
    List<ProductRes> findAll();

    // 2. Lấy chi tiết sản phẩm theo ID
    ProductRes findById(Long id);

    // 3. Thêm sản phẩm mới
    ProductRes save(ProductRep req);
}
