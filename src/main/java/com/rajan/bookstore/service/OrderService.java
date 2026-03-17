package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.OrderRequest;
import com.rajan.bookstore.dto.OrderResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface OrderService {

    OrderResponse placeOrder(OrderRequest request);

    Page<OrderResponse> getAllOrders(int page, int size);

    OrderResponse getOrderById(Long id);

    OrderResponse updateOrderStatus(Long id, String status);
}