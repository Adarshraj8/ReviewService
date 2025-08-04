package UberBackend.UberReviewService.models;



public class ReviewDetailsDTO {
    private Review review;
    private Passenger passenger;
    private Driver driver;

    public ReviewDetailsDTO(Review review, Passenger passenger, Driver driver) {
        this.review = review;
        this.passenger = passenger;
        this.driver = driver;
    }

	public Review getReview() {
		return review;
	}

	public void setReview(Review review) {
		this.review = review;
	}

	public Passenger getPassenger() {
		return passenger;
	}

	public void setPassenger(Passenger passenger) {
		this.passenger = passenger;
	}

	public Driver getDriver() {
		return driver;
	}

	public void setDriver(Driver driver) {
		this.driver = driver;
	}

    
}
