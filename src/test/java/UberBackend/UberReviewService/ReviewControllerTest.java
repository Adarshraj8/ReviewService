package UberBackend.UberReviewService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import UberBackend.UberReviewService.adapters.CreateReviewDtoToReviewAdapter;
import UberBackend.UberReviewService.controller.ReviewController;
import UberBackend.UberReviewService.dtos.CreateReviewDtos;
import UberBackend.UberReviewService.dtos.ReviewDto;
import UberBackend.UberReviewService.models.Booking;
import UberBackend.UberReviewService.models.Review;
import UberBackend.UberReviewService.models.Review.ReviewBuilder;
import UberBackend.UberReviewService.services.ReviewService;
import jakarta.inject.Inject;

public class ReviewControllerTest {

	@InjectMocks
	private ReviewController reviewController;
	@Mock
	private ReviewService reviewService;
	@Mock
	private CreateReviewDtoToReviewAdapter createReviewDtoToReviewAdapter;
	@BeforeEach
	public void setUp() {
		MockitoAnnotations.initMocks(this);
	}
	
	@Test
	public void testgetReviewById_Success() {
		long reviewId=1L;
		Review mockReview = Review.builder().build();
		mockReview.setId(reviewId);
		//mocking
		when(reviewService.findReviewById(reviewId)).thenReturn(Optional.of(mockReview));
		//perform the test
		ResponseEntity<?> response = reviewController.getReviewById(reviewId);
		  
		 //assertions
		assertEquals(HttpStatus.OK, response.getStatusCode());
         Optional<Review> returnReviewId = (Optional<Review>) response.getBody();
         
         assertEquals(reviewId, returnReviewId.get().getId());
	}
	
	
	@Test
	public void testgetReviewById_NOTFOUND() {
		long reviewId=1L;
//		Review mockReview = Review.builder().build();
//		mockReview.setId(reviewId);
		//mocking
		when(reviewService.findReviewById(reviewId)).thenReturn(Optional.empty());
		//perform the test
		ResponseEntity<?> response = reviewController.getReviewById(reviewId);
		  
		 //assertions
		assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
         Optional<Review> returnReviewId = (Optional<Review>) response.getBody();
         
         assertEquals(reviewId, returnReviewId.get().getId());
	}
	
	
	@Test
	public void testcreateReview_Success() {
		CreateReviewDtos requestDto = new CreateReviewDtos();
		requestDto.setContent("Test Review Content");
		requestDto.setRating(4.5);
		requestDto.setReviewId(1L);
		Booking booking = new Booking();
		booking.setId(1L);
		requestDto.setReviewId(booking.getId());
		
		Review incomingReview = Review.builder()
	            .content(requestDto.getContent())
	            .rating(requestDto.getRating())
	            .booking(booking)
	            .build();
		  // 3. Simulate adapter converting DTO to Review
		when(createReviewDtoToReviewAdapter.converDto(requestDto)).thenReturn(incomingReview);
		Review savedReview = Review.builder()
	            .content(incomingReview.getContent())
	            .rating(incomingReview.getRating())
	            .booking(incomingReview.getBooking())
	            .build();
		savedReview.setId(100L); 
		when(reviewService.createReview(incomingReview)).thenReturn(savedReview);
		 // 4. Perform controller method call
		 ResponseEntity<?> response = reviewController.createReview(requestDto);
		 
		   // 5. Assertions
		    assertEquals(HttpStatus.CREATED, response.getStatusCode());
		    
		    // Check body is of type ReviewDto
		    assertTrue(response.getBody() instanceof ReviewDto);

		    ReviewDto reviewDto = (ReviewDto) response.getBody();
		    assertEquals(savedReview.getId(), reviewDto.getId());
		    assertEquals(savedReview.getContent(), reviewDto.getContent());
		    assertEquals(savedReview.getRating(), reviewDto.getRating());
		    assertEquals(savedReview.getBooking().getId(), reviewDto.getBooking());
	}
	
	@Test
	public void testupdateReview_success() {
		long reviewId=1L;
		Booking booking = new Booking();
		booking.setId(1L);
	    Review request = Review.builder()
		.content("this is Test")
		.rating(5.0)
		.booking(booking)
		.build();
	    request.setId(reviewId); // simulate existing review
	    // Mock the service layer
		when(reviewService.updateReview(request,reviewId)).thenReturn(request);
		   // Call controller method
		 ResponseEntity<Review> response = reviewController.updateReview(reviewId, request);
		
		  // ✅ Assertions
		    assertEquals(HttpStatus.OK, response.getStatusCode());      // 1. Check status
		    assertEquals(request, response.getBody());                  // 2. Check returned review
	}
}
