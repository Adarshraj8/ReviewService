package UberBackend.UberReviewService.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import UberBackend.UberReviewService.models.Review;
import UberBackend.UberReviewService.repositories.ReviewRepositories;

@Service
public class ReviewServiceImpl implements ReviewService {

	private ReviewRepositories reviewRepositories;
	
	 public ReviewServiceImpl(ReviewRepositories reviewRepositories) {
		 this.reviewRepositories=reviewRepositories;
	 }
	@Override
	public Optional<Review> findReviewById(Long id) {
		// TODO Auto-generated method stub
		return reviewRepositories.findById(id);
	}

	@Override
	public List<Review> findAllReviews() {
		// TODO Auto-generated method stub
		return reviewRepositories.findAll();
	}

	@Override
	public boolean deleteReviewById(Long id) {
		// TODO Auto-generated method stub
		try {
			reviewRepositories.deleteById(id);
			return true;
		}catch(Exception e) {
			return false;
		}
		
		
	}
	@Override
	public Review createReview(Review review) {
		
		return reviewRepositories.save(review);
	}
	@Override
	public Review updateReview(Review review, Long id) {
		return reviewRepositories.save(review);
	}

}
