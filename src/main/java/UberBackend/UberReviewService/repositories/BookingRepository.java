package UberBackend.UberReviewService.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import UberBackend.UberReviewService.models.Booking;
import UberBackend.UberReviewService.models.Driver;
import UberBackend.UberReviewService.models.Review;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

	//@EntityGraph(attributePaths = {"driver"})
	//List<Booking> findAllByDriverId(Long driverId);
	
	//List<Booking> findAllByDriverIn(List<Driver> drivers);
	
	
}
