package UberBackend.UberReviewService.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class PassengerReview extends Review{

	@Column(nullable = false)
	private String passengerReviewContent;
	@Column(nullable = false)
	private String passengerRating;
}
