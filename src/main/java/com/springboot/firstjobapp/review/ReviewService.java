package com.springboot.firstjobapp.review;


import java.util.List;

public interface ReviewService {

    List<Review> getAllReviews(Long companyId);

    boolean addReview(Long id,Review review);

    Review getReviewById(Long companyId, Long reviewId);

    boolean updateReview(Long companyId, Long reviewID, Review review);

    boolean deleteByReviewId(Long companyId, Long reviewId);
}


