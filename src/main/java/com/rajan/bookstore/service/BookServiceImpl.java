package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.BookRequest;
import com.rajan.bookstore.dto.BookResponse;
import com.rajan.bookstore.entity.Book;
import com.rajan.bookstore.exception.ResourceNotFoundException;
import com.rajan.bookstore.mapper.BookMapper;
import com.rajan.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper; // Injecting the modern structural mapper

    @Override
    @Transactional
    public BookResponse addBook(BookRequest request) {
        // Use mapper to convert DTO to Entity cleanly
        Book book = bookMapper.toEntity(request);
        Book savedBook = bookRepository.save(book);
        return bookMapper.toResponse(savedBook);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getAllBooks() {
        // Maps all active books from entity list to record list
        return bookRepository.findAll().stream()
                .map(bookMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + id));
        return bookMapper.toResponse(book);
    }

    @Override
    @Transactional
    public BookResponse updateBook(Long id, BookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + id));

        // Mutate fields via record methods safely
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setPrice(request.price());
        book.setStockQuantity(request.stock());
        book.setGenre(request.genre());
        book.setIsbn(request.isbn());
        book.setDescription(request.description());
        book.setImageUrl(request.imageUrl());

        Book updatedBook = bookRepository.save(book);
        return bookMapper.toResponse(updatedBook);
    }

    @Override
    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + id));

        // This automatically triggers soft delete via @SQLDelete under the hood
        bookRepository.delete(book);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> getAllBooks(Pageable pageable) {
        // Maps Page<Book> to Page<BookResponse> cleanly
        return bookRepository.findAll(pageable)
                .map(bookMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> searchBooks(String title, Pageable pageable) {
        // Filters only active records and wraps with custom response envelope
        return bookRepository.findByTitleContainingIgnoreCase(title, pageable)
                .map(bookMapper::toResponse);
    }

    // ==========================================
    // RECYCLE BIN / SOFT DELETE IMPLEMENTATION
    // ==========================================

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getRecycleBin() {
        return bookRepository.findTrashAll().stream()
                .map(bookMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public BookResponse restoreBook(Long id) {
        // Double check item exists inside the soft-deleted collection state
        bookRepository.findTrashById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found in Trash with ID: " + id));

        // Perform native modifications state change
        bookRepository.restoreById(id);

        // Fetch back active element instance to render return response mapping
        Book restoredBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Operational error syncing state restore"));

        return bookMapper.toResponse(restoredBook);
    }
}