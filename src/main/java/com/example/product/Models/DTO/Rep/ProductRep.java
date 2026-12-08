package com.example.product.Models.DTO.Rep;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRep(
        @NotBlank(message = "Tên không được để trống")
        String name,
        @NotBlank(message = "SKU is required")
        String sku,
        @NotNull(message = "Import price is required")
        @PositiveOrZero(message = "Import price must not be negative")
        @Digits(integer = 17, fraction = 2)
        BigDecimal importPrice,
        @NotNull(message = "Sell price is required")
        @Positive(message = "Sell price must be greater than 0")
        @Digits(integer = 17, fraction = 2)
        BigDecimal sellPrice,
        @NotNull(message = "Stock quantity is required")
        @PositiveOrZero(message = "Stock quantity must not be negative")
        Integer stockQuantity
) {
}
