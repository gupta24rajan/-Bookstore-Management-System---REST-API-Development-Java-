package com.rajan.bookstore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record BookRequest(
        @NotBlank(message = "Book title cannot be blank")
        String title,

        @NotBlank(message = "Author name cannot be blank")
        String author,

        String genre,

        @NotBlank(message = "ISBN identifier is required")
        String isbn,

        @NotNull(message = "Price cannot be null")
        @PositiveOrZero(message = "Price must be zero or a positive amount")
        Double price,

        String description,

        @NotNull(message = "Stock level cannot be null")
        @Min(value = 0, message = "Stock cannot be less than zero")
        Integer stock,

        String imageUrl
) {}


