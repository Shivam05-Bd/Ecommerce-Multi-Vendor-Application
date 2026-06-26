package com.yaksh.Service;

import com.yaksh.Request.CreateReviewRequest;
import com.yaksh.model.Product;
import com.yaksh.model.Review;
import com.yaksh.model.User;

import java.util.List;

public interface ReviewService  {
    Review createReview(CreateReviewRequest req,
                        User user,
                        Product product);
    List<Review> getReviewByProductId(Long productId);

    Review updateReview(Long reviewId, double reviewText, double rating, Long userId) throws Exception;

    void deleteReview(Long reviewId,Long userId) throws Exception;

    Review getReviewById(Long reviewId) throws Exception;
}
