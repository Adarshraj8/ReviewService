package UberBackend.UberReviewService.services;

import java.util.List;
import java.util.Optional;

import UberBackend.UberReviewService.models.Review;

public interface ReviewService {

	public Review createReview(Review review);
	public Optional<Review> findReviewById(Long id);
	
	public List<Review> findAllReviews();
	public Review updateReview(Review review,Long id);
	public boolean deleteReviewById(Long id);
}
