package com.rajan.bookstore.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String customerName;
    private String email;
    private String status;
    private Double totalPrice;
    private LocalDateTime orderDate;
    private List<OrderItemResponse> items;

    @Getter
    @Setter
    @Builder
    public static class OrderItemResponse {
        private String bookTitle;
        private Integer quantity;
        private Double price;
    }
}