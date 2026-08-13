package ng.rideHailingApp.data.repositories;

import ng.rideHailingApp.data.models.Driver;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DriverRepository extends MongoRepository <Driver, String>{
}
