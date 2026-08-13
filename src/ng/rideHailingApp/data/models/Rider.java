package ng.rideHailingApp.data.models;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Rider extends User{
    private float rating;
    private String paymentMethod;
}
