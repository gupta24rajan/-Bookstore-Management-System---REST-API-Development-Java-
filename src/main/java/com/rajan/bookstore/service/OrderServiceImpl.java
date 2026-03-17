package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.OrderRequest;
import com.rajan.bookstore.dto.OrderResponse;
import com.rajan.bookstore.entity.*;
import com.rajan.bookstore.repository.*;
import com.rajan.bookstore.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        Order order = Order.builder()
                .user(user)
                .customerName(user.getName())
                .email(user.getEmail())
                .orderDate(LocalDateTime.now())
                .status("PENDING")
                .orderItems(new ArrayList<>())
                .build();

        double total = 0;

        for (OrderRequest.OrderItemRequest itemReq : request.getItems()) {
            Book book = bookRepository.findById(itemReq.getBookId())
                    .orElseThrow(() -> new ResourceNotFoundException("Book not found ID: " + itemReq.getBookId()));

            int currentStock = (book.getStockQuantity() != null) ? book.getStockQuantity() : 0;
            if (currentStock < itemReq.getQuantity()) {
                throw new RuntimeException("Insufficient stock for: " + book.getTitle());
            }

            Double bookPrice = (book.getPrice() != null) ? book.getPrice() : 0.0;

            OrderItem orderItem = OrderItem.builder()
                    .book(book)
                    .quantity(itemReq.getQuantity())
                    .price(bookPrice)
                    .order(order)
                    .build();

            book.setStockQuantity(currentStock - itemReq.getQuantity());
            bookRepository.save(book);

            order.getOrderItems().add(orderItem);
            total += bookPrice * itemReq.getQuantity();
        }

        order.setTotalPrice(total);
        return mapToResponse(orderRepository.save(order));
    }

    @Override
    public Page<OrderResponse> getAllOrders(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("orderDate").descending());
        return orderRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found ID: " + id));
        return mapToResponse(order);
    }

    @Override
    public OrderResponse updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found ID: " + id));
        order.setStatus(status.toUpperCase());
        return mapToResponse(orderRepository.save(order));
    }

    private OrderResponse mapToResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .email(order.getEmail())
                .status(order.getStatus())
                .totalPrice(order.getTotalPrice())
                .orderDate(order.getOrderDate())
                .items(order.getOrderItems().stream().map(item ->
                        OrderResponse.OrderItemResponse.builder()
                                .bookTitle(item.getBook().getTitle())
                                .quantity(item.getQuantity())
                                .price(item.getPrice())
                                .build()
                ).collect(Collectors.toList()))
                .build();
    }
}