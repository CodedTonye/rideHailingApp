package ng.rideHailingApp.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document
public class Ride {
    @Id
    private String rideId;
    private float fare;
    private LocalDateTime requestedAt;
}
