package UberBackend.UberReviewService.models;

import java.util.Date;

import org.hibernate.annotations.ManyToAny;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;

import UberBackend.UberReviewService.services.PostgreSQLEnumType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Booking extends BaseModel {

    
    @Enumerated(EnumType.STRING)
    @Type(PostgreSQLEnumType.class) // Force Hibernate to recognize PostgreSQL ENUM
    @Column(name = "booking_status", nullable = false)
    private BookingStatus bookingStatus;
    
    @Temporal(value = TemporalType.TIMESTAMP)
    private Date startTime;

    @Temporal(value = TemporalType.TIMESTAMP)
    private Date endTime;

    private Long totalDistance;
    
    @ManyToOne(fetch = FetchType.LAZY)
    private Driver driver;//booking has one driver
   // A driver completes one booking, then picks up another ride.
    // A ride (Booking) is always assigned to a single Driver.
    @ManyToOne(fetch = FetchType.LAZY)
    private Passenger passenger;
   // A user (Passenger) books multiple rides over different days.
    //Each ride (Booking) is linked to a single Passenger.
}
