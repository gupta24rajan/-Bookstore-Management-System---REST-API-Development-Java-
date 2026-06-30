package com.rajan.bookstore.mapper;

import com.rajan.bookstore.dto.BookRequest;
import com.rajan.bookstore.dto.BookResponse;
import com.rajan.bookstore.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book toEntity(BookRequest request) {
        if (request == null) return null;

        return Book.builder()
                .title(request.title())
                .author(request.author())
                .genre(request.genre())
                .isbn(request.isbn())
                .description(request.description())
                .imageUrl(request.imageUrl())
                .price(request.price())
                .stockQuantity(request.stock())
                .build();
    }

    public BookResponse toResponse(Book book) {
        if (book == null) return null;

        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getIsbn(),
                book.getPrice(),
                book.getDescription(),
                book.getStockQuantity(),
                book.getImageUrl()
        );
    }
}


