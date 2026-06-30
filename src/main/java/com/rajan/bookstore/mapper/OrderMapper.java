package com.rajan.bookstore.mapper;

import com.rajan.bookstore.dto.OrderItemResponse;
import com.rajan.bookstore.dto.OrderResponse;
import com.rajan.bookstore.entity.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order order) {
        if (order == null) return null;

        // Aapke naye record schema mapping parameters ke mutabik transformation logic
        List<OrderItemResponse> itemResponses = order.getOrderItems().stream()
                .map(item -> new OrderItemResponse(
                        item.getBook().getTitle(),
                        item.getQuantity(),
                        item.getPrice()
                ))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getUser().getUsername(), // dynamically maps user context
                order.getUser().getEmail(),
                order.getStatus().toString(),
                order.getTotalPrice(), // Entity configuration property fields map
                order.getOrderDate(),
                itemResponses
        );
    }
}
