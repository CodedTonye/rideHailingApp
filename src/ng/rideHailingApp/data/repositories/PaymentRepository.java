package ng.rideHailingApp.data.repositories;

import ng.rideHailingApp.data.models.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PaymentRepository extends MongoRepository <Payment, String> {
}
