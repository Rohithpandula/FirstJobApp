package com.springboot.firstjobapp.review.impl;

import com.springboot.firstjobapp.company.Company;
import com.springboot.firstjobapp.company.CompanyService;
import com.springboot.firstjobapp.review.Review;
import com.springboot.firstjobapp.review.ReviewController;
import com.springboot.firstjobapp.review.ReviewRepository;
import com.springboot.firstjobapp.review.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService {

    private ReviewRepository reviewRepository;
    private CompanyService companyService;

    public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.companyService= companyService;
    }

    @Override
    public List<Review> getAllReviews(Long companyId) {
        if(companyService.getCompanyByID(companyId)!=null) {
            return reviewRepository.findByCompanyId(companyId);
        }else {
            return null;
        }
    }

    @Override
    public boolean addReview(Long id,Review review) {
        if(companyService.getCompanyByID(id)!= null){
            review.setCompany(companyService.getCompanyByID(id));
            reviewRepository.save(review);
            return true;
        }
        else {
            return false;
        }



    }

    @Override
    public Review getReviewById(Long companyId, Long reviewId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);
        return reviews.stream()
                .filter
                        (review -> review.getId().equals(reviewId))
                .findFirst().orElse(null);


//        if(companyService.getCompanyByID(companyId)!= null){
//            return reviewRepository.findById(reviewId).orElse(null);
//        }
//        else {
//            return null;
//        }

    }

    @Override
    public boolean updateReview(Long companyId, Long reviewID, Review updatedReview) {
        //Optional<Review> reviewOptional = reviewRepository.findById(reviewID);

        if(companyService.getCompanyByID(companyId)!=null){
            updatedReview.setCompany((companyService.getCompanyByID(companyId)));
            updatedReview.setId(reviewID);

            //updatedReview.setTitle(updatedReview.getTitle());
            //updatedReview.setDescription(updatedReview.getDescription());

            reviewRepository.save(updatedReview);
            return true;
        }else {
            return false;
        }

    }

    @Override
    public boolean deleteByReviewId(Long companyId, Long reviewId) {

        if
        (companyService.getCompanyByID(companyId)!=null
                && reviewRepository.existsById(reviewId)) {

            Review review = reviewRepository.findById(reviewId).orElse(null);
            Company company = review.getCompany();
            company.getReviews().remove(review);
            review.setCompany(null);
            companyService.updateCompanyById(company, companyId);
            reviewRepository.deleteById(reviewId);
            return true;
        }else {
            return false;
        }

    }


    }


