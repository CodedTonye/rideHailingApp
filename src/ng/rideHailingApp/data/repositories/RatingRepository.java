package ng.rideHailingApp.data.repositories;

import ng.rideHailingApp.data.models.Rating;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RatingRepository extends MongoRepository <Rating, String> {
}
