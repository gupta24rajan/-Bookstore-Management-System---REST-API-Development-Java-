package com.rajan.bookstore.controller;

import com.rajan.bookstore.dto.BookRequest;
import com.rajan.bookstore.dto.BookResponse;
import com.rajan.bookstore.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/books")
@Tag(name = "Books APIs", description = "Endpoints for managing book catalog, pagination, and recycle bin state")
public class BookController {

    private final BookService bookService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Add a new book", description = "ADMIN ONLY: Requires a verified Admin JWT.")
    @ApiResponse(responseCode = "201", description = "Created: Book successfully added")
    @ApiResponse(responseCode = "403", description = "Forbidden: Only admins can add books")
    @ApiResponse(responseCode = "401", description = "Unauthorized: Missing or invalid token")
    public ResponseEntity<BookResponse> addBook(@Valid @RequestBody BookRequest request) {
        BookResponse createdBook = bookService.addBook(request);
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "List all active books or search by title", description = "Retrieve a paginated list of active books. Supports automatic sorting via URL parameters (e.g., ?sort=price,desc).")
    public ResponseEntity<Page<BookResponse>> getAllBooks(
            @RequestParam(required = false) String title,
            @PageableDefault(page = 0, size = 10, sort = "title", direction = Sort.Direction.ASC) Pageable pageable) {

        if (title == null || title.trim().isEmpty()) {
            return ResponseEntity.ok(bookService.getAllBooks(pageable));
        }
        return ResponseEntity.ok(bookService.searchBooks(title, pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get active book by ID")
    @ApiResponse(responseCode = "404", description = "Not Found: Book does not exist or has been soft-deleted")
    public ResponseEntity<BookResponse> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update book details", description = "ADMIN ONLY: Requires a verified Admin JWT.")
    @ApiResponse(responseCode = "403", description = "Forbidden: Only admins can update books")
    @ApiResponse(responseCode = "401", description = "Unauthorized: Missing or invalid token")
    @ApiResponse(responseCode = "404", description = "Not Found: Target book not found")
    public ResponseEntity<BookResponse> updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        return ResponseEntity.ok(bookService.updateBook(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Soft delete a book", description = "ADMIN ONLY: Moves the book to the Recycle Bin instead of hard-dropping from DB.")
    @ApiResponse(responseCode = "24", description = "No Content: Book moved to trash bin safely")
    @ApiResponse(responseCode = "403", description = "Forbidden: Only admins can delete books")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    // =========================================================
    // RECYCLE BIN FEATURES (NEW ARCHITECTURE)
    // =========================================================

    @GetMapping("/trash")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "View Recycle Bin", description = "ADMIN ONLY: Retrieve all soft-deleted books currently stored in the database.")
    @ApiResponse(responseCode = "403", description = "Forbidden: Only admins can access trash bin logs")
    public ResponseEntity<List<BookResponse>> getRecycleBin() {
        return ResponseEntity.ok(bookService.getRecycleBin());
    }

    @PutMapping("/trash/{id}/restore")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Restore a soft-deleted book", description = "ADMIN ONLY: Restores a book from the Recycle Bin back to the live catalog.")
    @ApiResponse(responseCode = "200", description = "OK: Book successfully restored and active")
    @ApiResponse(responseCode = "404", description = "Not Found: Target book wasn't found inside the trash bin state")
    public ResponseEntity<BookResponse> restoreBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.restoreBook(id));
    }
}