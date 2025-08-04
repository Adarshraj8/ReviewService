package UberBackend.UberReviewService.adapters;

import UberBackend.UberReviewService.dtos.CreateReviewDtos;
import UberBackend.UberReviewService.models.Review;

public interface CreateReviewDtoToReviewAdapter {

	public Review converDto(CreateReviewDtos createReviewDtos);
}
