package com.rajan.bookstore.dto;

import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        String customerName,
        String email,
        String status,
        Double totalPrice,
        LocalDateTime orderDate,
        List<OrderItemResponse> items
) {}