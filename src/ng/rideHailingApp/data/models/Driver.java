package ng.rideHailingApp.data.models;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Driver extends User{
    private String licenceNo;
    private boolean isAvailable;
    private float rating;
}
