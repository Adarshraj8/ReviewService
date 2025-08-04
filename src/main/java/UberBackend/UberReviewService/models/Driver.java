package UberBackend.UberReviewService.models;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Driver extends BaseModel{

	private String name;
	@Column(nullable = false,unique = true)
	private String licenseNumber;
	

	//1:n driver has many booking or booking belong to driver
	@OneToMany(mappedBy ="driver",fetch = FetchType.LAZY)
	@Fetch(FetchMode.SUBSELECT)
	@JsonIgnore
	List<Booking> bookings = new ArrayList<>();
}
//This tells Hibernate:Load all drivers with one query, and When bookings is accessed, fetch all bookings in a subselect instead of N separate queries.
