package UberBackend.UberReviewService.adapters;

import java.util.Optional;

import org.springframework.stereotype.Component;

import UberBackend.UberReviewService.dtos.CreateReviewDtos;
import UberBackend.UberReviewService.models.Booking;
import UberBackend.UberReviewService.models.Review;
import UberBackend.UberReviewService.repositories.BookingRepository;

@Component
public class CreateReviewDtoToReviewAdapterImpl implements CreateReviewDtoToReviewAdapter{

	private BookingRepository bookingRepository;
	
	 public CreateReviewDtoToReviewAdapterImpl(BookingRepository bookingRepository) {
		 this.bookingRepository=bookingRepository;
	 }
	@Override
	public Review converDto(CreateReviewDtos createReviewDtos) {
		Optional<Booking> booking = bookingRepository.findById(createReviewDtos.getReviewId());
		if(booking.isEmpty()) {
			return null;
		}
		Review review = Review.builder()
				.rating(createReviewDtos.getRating())
				.booking(booking.get())
				.content(createReviewDtos.getContent())
				.build();
		return review;
	}

}
