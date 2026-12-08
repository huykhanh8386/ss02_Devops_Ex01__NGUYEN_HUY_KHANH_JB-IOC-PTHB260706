package com.example.product.Models.wrapper;

public record ApiResponse<T>(
        T data,
        int status,
        String message
) {
}
