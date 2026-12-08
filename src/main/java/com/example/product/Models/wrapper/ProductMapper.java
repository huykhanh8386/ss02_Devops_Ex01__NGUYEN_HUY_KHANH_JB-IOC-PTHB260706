package com.example.product.Models.wrapper;

import com.example.product.Models.DTO.Rep.ProductRep;
import com.example.product.Models.DTO.Res.ProductRes;
import com.example.product.Models.Entities.Product;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductRep req);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "sellPrice", target = "sellPrice")
    ProductRes toResponse(Product product);

    List<ProductRes> toResponseList(List<Product> products);
}
