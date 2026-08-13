package ng.rideHailingApp.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class User {
    @Id
    private String riderId;
    private String email;
    private String phoneNumber;
    private String password;
    private String fullName;
}
