package com.rajan.bookstore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    private String genre;

    private String isbn;

    @NotNull
    private Double price;

    private String description;

    @NotNull
    private Integer stock;

    private String imageUrl;
}


