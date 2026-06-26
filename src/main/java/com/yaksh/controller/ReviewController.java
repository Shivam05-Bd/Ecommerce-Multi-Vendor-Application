//package com.yaksh.controller;
//
//
//import com.yaksh.Request.CreateReviewRequest;
//import com.yaksh.Service.ProductService;
//import com.yaksh.Service.ReviewService;
//import com.yaksh.Service.UserService;
//import com.yaksh.model.Product;
//import com.yaksh.model.Review;
//import com.yaksh.model.User;
//import com.yaksh.response.ApiResponse;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RequiredArgsConstructor
//@RestController
//@RequestMapping("/api")
//public class ReviewController {
//    private final ReviewService reviewService;
//    private final UserService userService;
//    private final ProductService productService;
//
//    @GetMapping("/products/{productId}/reviews")
//    public ResponseEntity<List<Review>> getReviewByProductId(
//            @PathVariable Long productId) {
//        List<Review> reviews = reviewService.getReviewByProductId(productId);
//        return ResponseEntity.ok(reviews);
//    }
//
//
//    @PatchMapping("/products/{productId/reviews}")
//    public ResponseEntity<Review> writeRequest(
//            @RequestBody CreateReviewRequest req,
//            @PathVariable Long productId,
//            @RequestHeader("Authorization") String jwt) throws Exception {
//            User user = userService.findUserByJwtToken(jwt);
//            Product product = productService.findProductById(productId);
//
//            Review review = reviewService.createReview(
//                    req, user, product
//            );
//            return ResponseEntity.ok(review);
//        }
//        @PatchMapping("/reviews/{reviewId}")
//    public ResponseEntity<Review> updateReview(
//            @RequestBody CreateReviewRequest req,
//            @PathVariable Long reviewId,
//            @RequestHeader("Authorization") String jwt) throws Exception{
//        User user = userService.findUserByJwtToken(jwt);
//
//        Review review = reviewService.updateReview(
//                reviewId,
//                req.getReviewText(),
//                req.getReviewRating(),
//                user.getId()
//        );
//        return  ResponseEntity.ok(review);
//        }
//
//        @DeleteMapping("/reviews/{reviewId}")
//    public ResponseEntity<ApiResponse> deleteReview(
//            @PathVariable Long reviewId,
//            @RequestHeader("Authorization") String jwt) throws Exception{
//        User user = userService.findUserByJwtToken(jwt);
//        reviewService.deleteReview(reviewId,user.getId());
//        ApiResponse res = new ApiResponse();
//        res.setMessage("Review deleted successfully");
//
//        return ResponseEntity.ok(res);
//        }
//
//
//
//}

package com.yaksh.controller;

import com.yaksh.Request.CreateReviewRequest;
import com.yaksh.Service.ProductService;
import com.yaksh.Service.ReviewService;
import com.yaksh.Service.UserService;
import com.yaksh.model.Product;
import com.yaksh.model.Review;
import com.yaksh.model.User;
import com.yaksh.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;
    private final UserService userService;
    private final ProductService productService;

    @GetMapping("/products/{productId}/reviews")
    public ResponseEntity<List<Review>> getReviewByProductId(
            @PathVariable Long productId) {
        List<Review> reviews = reviewService.getReviewByProductId(productId);
        return ResponseEntity.ok(reviews);
    }

    // TYPO FIXED: {productId} ka closing bracket miss tha
    @PostMapping("/products/{productId}/reviews")
    public ResponseEntity<Review> writeRequest(
            @RequestBody CreateReviewRequest req,
            @PathVariable Long productId,
            @RequestHeader("Authorization") String jwt) throws Exception {

        // Make sure your UserService has findUserByJwtToken
        User user = userService.findUserByJwtToken(jwt);
        Product product = productService.findProductById(productId);

        Review review = reviewService.createReview(req, user, product);
        return ResponseEntity.ok(review);
    }

    @PatchMapping("/reviews/{reviewId}")
    public ResponseEntity<Review> updateReview(
            @RequestBody CreateReviewRequest req,
            @PathVariable Long reviewId,
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserByJwtToken(jwt);

        // Yahan dhyan dein: check karein ki req.getReviewText() String hi return kare
        // Aur reviewService.updateReview ke parameters ka sequence sahi ho
        Review review = reviewService.updateReview(
                reviewId,
                Double.parseDouble(req.getReviewText()),   // Ye String hai
                req.getReviewRating(), // Ye double hai
                user.getId()
        );
        return ResponseEntity.ok(review);
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<ApiResponse> deleteReview(
            @PathVariable Long reviewId,
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserByJwtToken(jwt);
        reviewService.deleteReview(reviewId, user.getId());

        ApiResponse res = new ApiResponse();
        res.setMessage("Review deleted successfully");

        return ResponseEntity.ok(res);
    }
}