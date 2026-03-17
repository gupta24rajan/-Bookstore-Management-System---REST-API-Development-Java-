package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.BookRequest;
import com.rajan.bookstore.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookService {

    Book addBook(BookRequest request);

    List<Book> getAllBooks();

    Book getBookById(Long id);

    void deleteBook(Long id);

    Book updateBook(Long id, BookRequest request);

    Page<Book> getAllBooks(int page, int size);
    Page<Book> searchBooks(String title, int page, int size);
}
