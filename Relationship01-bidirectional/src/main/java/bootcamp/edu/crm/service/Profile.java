package bootcamp.edu.crm.service;

import bootcamp.edu.crm.dto.ProfileDto;
import org.springframework.http.ResponseEntity;

public interface Profile {
    ResponseEntity<ProfileDto> create(ProfileDto profile);
}
