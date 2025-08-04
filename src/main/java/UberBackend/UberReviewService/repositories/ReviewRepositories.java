package UberBackend.UberReviewService.repositories;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import UberBackend.UberReviewService.models.Driver;
import UberBackend.UberReviewService.models.Passenger;
import UberBackend.UberReviewService.models.Review;
import UberBackend.UberReviewService.models.ReviewDetailsDTO;

@Repository
public interface ReviewRepositories extends JpaRepository<Review, Long>{

	Integer countAllByRatingIsLessThanEqual(Integer givenRating);
	
	List<Review> findAllByRatingIsLessThanEqual(Integer givenRating);
    
	List<Review> findAllByCreateAtBefore(Date date);
   
	@Query("select r from Booking b inner join Review r where b.id= :bookingId")
	Review findReviewByBookingId(Long bookingId);
	
	@Query("SELECT new UberBackend.UberReviewService.models.ReviewDetailsDTO(r, b.passenger, b.driver) " +
		       "FROM Review r " +
		       "JOIN r.booking b " +
		       "WHERE b.id = :bookingId")
		ReviewDetailsDTO findDriverPassengerReviewByBookingId(@Param("bookingId") Long bookingId);


}

class custom{
	public Review review;
	public Passenger passenger;
	public Driver driver;
	
	public custom(Review review,Passenger passenger,Driver driver) {
		this.driver=driver;
		this.passenger=passenger;
		this.driver=driver;
	}
}