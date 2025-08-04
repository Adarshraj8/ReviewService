package UberBackend.UberReviewService.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import UberBackend.UberReviewService.adapters.CreateReviewDtoToReviewAdapter;
import UberBackend.UberReviewService.dtos.CreateReviewDtos;
import UberBackend.UberReviewService.dtos.ReviewDto;
import UberBackend.UberReviewService.models.Review;
import UberBackend.UberReviewService.services.ReviewService;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final CreateReviewDtoToReviewAdapter createReviewDtoToReviewAdapter;
    public ReviewController(ReviewService reviewService,
    		CreateReviewDtoToReviewAdapter createReviewDtoToReviewAdapter) {
        this.reviewService = reviewService;
        this.createReviewDtoToReviewAdapter=createReviewDtoToReviewAdapter;
    }

    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews() {
          List<Review> reviews = this.reviewService.findAllReviews();
          return new ResponseEntity<>(reviews,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getReviewById(@PathVariable Long id) {
    	try {
        Optional<Review> review = reviewService.findReviewById(id);
        if(review.isPresent()) {
           return new ResponseEntity<>(review,HttpStatus.OK);
        }
        else {
        	 return new ResponseEntity<>("Review not found",HttpStatus.NOT_FOUND);
        }
    	}catch(Exception e) {
    		return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
    	}
    }

    @PostMapping
    public ResponseEntity<?> createReview(@RequestBody CreateReviewDtos request) {
        Review incomingReview =this.createReviewDtoToReviewAdapter.converDto(request);
        if(incomingReview==null) {
        	return  new ResponseEntity<>("Invalid Arguments",HttpStatus.BAD_REQUEST);
        }
        Review review = this.reviewService.createReview(incomingReview);
        ReviewDto response = ReviewDto.builder()
        		.id(review.getId())
        		.content(review.getContent())
        		.rating(review.getRating())
        		.booking(review.getBooking().getId())
        		.createdAt(review.getCreateAt())
        		.updatedAt(review.getUpdatedAt())
        		.build();
        
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Review> updateReview(@PathVariable Long id, @RequestBody Review review) {
        review.setId(id);  // Ensure the ID is set before updating
        Review updatedReview = reviewService.updateReview(review, id);
        return ResponseEntity.ok(updatedReview);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReview(@PathVariable Long id) {
        boolean deleted = reviewService.deleteReviewById(id);
        try {
        if (!deleted)
            return new ResponseEntity<>("Unable to delete Review",HttpStatus.INTERNAL_SERVER_ERROR);
        return new ResponseEntity<>("Review Deleted Successfully",HttpStatus.OK);
        }catch(Exception e){
        	 return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

