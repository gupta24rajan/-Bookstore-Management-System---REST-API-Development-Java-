package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.BookRequest;
import com.rajan.bookstore.entity.Book;
import com.rajan.bookstore.exception.ResourceNotFoundException;
import com.rajan.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public Book addBook(BookRequest request) {

        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .genre(request.getGenre())
                .isbn(request.getIsbn())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .price(request.getPrice())
                .stockQuantity(request.getStock())
                .build();

        return bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    }

    @Override
    public void deleteBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        bookRepository.delete(book);
    }

    @Override
    public Book updateBook(Long id, BookRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());
        book.setStockQuantity(request.getStock());
        book.setGenre(request.getGenre());
        book.setIsbn(request.getIsbn());
        book.setDescription(request.getDescription());
        book.setImageUrl(request.getImageUrl());
        return bookRepository.save(book);
    }

    @Override
    public Page<Book> getAllBooks(int page, int size) {
        // Sorting yahan hardcode ya parameter se handle hogi
        Pageable pageable = PageRequest.of(page, size, Sort.by("title"));
        return bookRepository.findAll(pageable);
    }

    @Override
    public Page<Book> searchBooks(String title, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("title"));
        return bookRepository.findByTitleContainingIgnoreCase(title, pageable);
    }

}