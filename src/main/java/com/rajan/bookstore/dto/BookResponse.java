package com.rajan.bookstore.dto;

import lombok.Builder;

@Builder
public record BookResponse(
        Long id,
        String title,
        String author,
        String genre,
        String isbn,
        Double price,
        String description,
        Integer stock,
        String imageUrl
) {}