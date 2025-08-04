package UberBackend.UberReviewService.dtos;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewDto {

	private Long id;
	private String content;
	private Double rating;
	private Long booking;
	private Date createdAt;
	private Date updatedAt;
}
