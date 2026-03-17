package com.rajan.bookstore.service;

import com.rajan.bookstore.dto.ReviewRequest;
import com.rajan.bookstore.entity.Book;
import com.rajan.bookstore.entity.Review;
import com.rajan.bookstore.repository.BookRepository;
import com.rajan.bookstore.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;

    @Override
    public Review addReview(Long bookId, ReviewRequest request) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Review review = new Review();
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setReviewerName(request.getReviewerName());
        review.setBook(book); // Relationship set kar rahe hain

        return reviewRepository.save(review);
    }

    @Override
    public Review updateReview(Long reviewId, ReviewRequest request) {
        Review existingReview = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        existingReview.setRating(request.getRating());
        existingReview.setComment(request.getComment());
        existingReview.setReviewerName(request.getReviewerName());

        return reviewRepository.save(existingReview);
    }

    @Override
    public void deleteReview(Long reviewId) {
        reviewRepository.deleteById(reviewId);
    }

    @Override
    public List<Review> getReviewsByBookId(Long bookId) {
        return reviewRepository.findByBookId(bookId);
    }
}
