package com.springboot.firstjobapp.review;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies/{companyId}")
public class ReviewController {

    private ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/reviews")
    public ResponseEntity<List<Review>>getAllReviewsByCompanyId(@PathVariable Long companyId){

        if(reviewService.getAllReviews(companyId) ==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{

            return new ResponseEntity<>(reviewService.getAllReviews(companyId), HttpStatus.OK);
        }
    }

    @PostMapping("/reviews")
    public ResponseEntity<String> addReview(@PathVariable Long companyId, @RequestBody Review review) {
        if (reviewService.addReview(companyId, review)) {
            return new ResponseEntity<>("Review Added Successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Company not found",HttpStatus.NOT_FOUND);

        }
    }

    @GetMapping("/reviews/{reviewId}")
    public ResponseEntity<Review> getReviewById(@PathVariable Long reviewId, @PathVariable Long companyId){

        if(reviewService.getReviewById(companyId, reviewId) != null)
            return new ResponseEntity<>(reviewService.getReviewById(companyId, reviewId), HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/reviews/{reviewId}")
    public ResponseEntity<String> updateReview
            (@PathVariable Long companyId, @PathVariable Long reviewId, @RequestBody Review review){

        boolean isReviewUpdated = reviewService.updateReview(companyId, reviewId, review);
        if(isReviewUpdated) {
            return new ResponseEntity<>("Review Updated successfully", HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Review ID not found", HttpStatus.NOT_FOUND);
        }

    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<String> deleteByReviewId(@PathVariable Long companyId, @PathVariable Long reviewId){

        boolean isdeleted = reviewService.deleteByReviewId(companyId, reviewId);
        if(isdeleted){
            return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}
