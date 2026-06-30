package com.rajan.bookstore.dto;

public record OrderItemResponse(
        String bookTitle,
        Integer quantity,
        Double price
) {
}
