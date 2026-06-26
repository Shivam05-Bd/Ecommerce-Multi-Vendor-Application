//package com.yaksh.Request;
//
//import java.util.List;
//
//public class CreateReviewRequest {
//
//    private String reviewText;
//    private double reviewRating;
//    private List<String> productImages;
//
//    public double getReviewText() {
//        return reviewText;
//    }
//
//    public double getReviewRating() {
//        return reviewRating;
//    }
//
//    public List<String> getProductImages() {
//        return productImages;
//    }
//}


package com.yaksh.Request;

import java.util.List;

public class CreateReviewRequest {

    private String reviewText;
    private double reviewRating;
    private List<String> productImages;

    // FIXED: Return type String hona chahiye na ki double
    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public double getReviewRating() {
        return reviewRating;
    }

    public void setReviewRating(double reviewRating) {
        this.reviewRating = reviewRating;
    }

    public List<String> getProductImages() {
        return productImages;
    }

    public void setProductImages(List<String> productImages) {
        this.productImages = productImages;
    }
}