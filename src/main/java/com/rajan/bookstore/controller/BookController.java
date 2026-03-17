package com.rajan.bookstore.controller;

import com.rajan.bookstore.dto.BookRequest;
import com.rajan.bookstore.entity.Book;
import com.rajan.bookstore.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/books")
@Tag(name = "Books APIs")
public class BookController {

    private final BookService bookService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Add a new book", description = "ADMIN ONLY: Requires a verified Admin JWT.")
    @ApiResponse(responseCode = "403", description = "Forbidden: Only admins can add books")
    @ApiResponse(responseCode = "401", description = "Unauthorized: Missing or invalid token")
    public Book addBook(@Valid @RequestBody BookRequest request) {
        return bookService.addBook(request);
    }

    @GetMapping
    @Operation(summary = "List all books", description = "Retrieve a list of all books with optional search and pagination.")
    public ResponseEntity<Page<Book>> getAllBooks(
            @RequestParam(required = false) String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy) {

        if (title == null || title.isEmpty()) {
            return ResponseEntity.ok(bookService.getAllBooks(page, size));
        }

        return ResponseEntity.ok(bookService.searchBooks(title, page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get book by ID")
    public Book getBook(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update book details", description = "ADMIN ONLY: Requires a verified Admin JWT.")
    @ApiResponse(responseCode = "403", description = "Forbidden: Only admins can update books")
    @ApiResponse(responseCode = "401", description = "Unauthorized: Missing or invalid token")
    public Book updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        return bookService.updateBook(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a book", description = "ADMIN ONLY: Requires a verified Admin JWT.")
    @ApiResponse(responseCode = "403", description = "Forbidden: Only admins can delete books")
    @ApiResponse(responseCode = "401", description = "Unauthorized: Missing or invalid token")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }

}