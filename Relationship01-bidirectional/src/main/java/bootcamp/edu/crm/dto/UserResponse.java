package bootcamp.edu.crm.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Integer id ;
    private String name;
    private String email;
    private ProfileDto profileid;
}
