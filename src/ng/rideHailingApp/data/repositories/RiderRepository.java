package ng.rideHailingApp.data.repositories;

import ng.rideHailingApp.data.models.Rider;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RiderRepository extends MongoRepository <Rider, String> {
}
