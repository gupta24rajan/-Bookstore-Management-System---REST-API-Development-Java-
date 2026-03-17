package com.rajan.bookstore.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BookResponse {

    private Long id;

    private String title;

    private String author;

    private String genre;

    private String isbn;

    private Double price;

    private String description;

    private Integer stock;

    private String imageUrl;
}
