package ng.rideHailingApp.data.repositories;

import ng.rideHailingApp.data.models.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RideRepository extends MongoRepository <Ride, String> {
}
