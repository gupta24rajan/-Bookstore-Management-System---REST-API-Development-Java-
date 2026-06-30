package com.rajan.bookstore.repository;

import com.rajan.bookstore.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Page<Book> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // ==========================================
    // SOFT DELETE & RECYCLE BIN FEATURES
    // ==========================================

    // 2. Trash/Recycle bin me padi saari soft-deleted books dekhne ke liye
    @Query(value = "SELECT * FROM books WHERE deleted = true", nativeQuery = true)
    List<Book> findTrashAll();

    // 3. Trash bin se kisi ek specific book ko fetch karne ke liye (Validation ke liye)
    @Query(value = "SELECT * FROM books WHERE id = :id AND deleted = true", nativeQuery = true)
    Optional<Book> findTrashById(@Param("id") Long id);

    // 4. Soft-deleted book ko wapas active (restore) karne ke liye
    @Modifying
    @Query(value = "UPDATE books SET deleted = false WHERE id = :id", nativeQuery = true)
    void restoreById(@Param("id") Long id);
}