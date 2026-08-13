package ng.rideHailingApp.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Payment {
    @Id
    private String paymentId;
    private float amount;
    private boolean isAvailable;

}
