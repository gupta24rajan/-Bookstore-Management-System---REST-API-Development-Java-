package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.BookRequest;
import com.rajan.bookstore.dto.BookResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookService {

    // 1. Naya Book Add karne ke liye
    BookResponse addBook(BookRequest request);

    // 2. Saari active books bina pagination ke nikalne ke liye
    List<BookResponse> getAllBooks();

    // 3. Kisi ek specific book ki details id se nikalne ke liye
    BookResponse getBookById(Long id);

    // 4. Book ko update karne ke liye
    BookResponse updateBook(Long id, BookRequest request);

    // 5. Soft Delete karne ke liye (Database se row delete nahi hogi, flag true hoga)
    void deleteBook(Long id);

    // 6. Pagination ke sath saari active books dekhne ke liye (Best Practice)
    Page<BookResponse> getAllBooks(Pageable pageable);

    // 7. Title ke basis par active books search karne ke liye with Pagination
    Page<BookResponse> searchBooks(String title, Pageable pageable);

    // ==========================================
    // RECYCLE BIN / SOFT DELETE FEATURES
    // ==========================================

    // 8. Trash me padi saari deleted books dekhne ke liye (Admin Feature)
    List<BookResponse> getRecycleBin();

    // 9. Deleted book ko wapas active catalogue me recover karne ke liye
    BookResponse restoreBook(Long id);
}