package com.rajan.bookstore.service;

import com.rajan.bookstore.entity.Review;
import com.rajan.bookstore.dto.ReviewRequest; // Create this DTO
import java.util.List;

public interface ReviewService {
    Review addReview(Long bookId, ReviewRequest request);
    Review updateReview(Long reviewId, ReviewRequest request);
    void deleteReview(Long reviewId);
    List<Review> getReviewsByBookId(Long bookId);
}