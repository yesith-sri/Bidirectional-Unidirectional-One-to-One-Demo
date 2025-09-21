package bootcamp.edu.crm.service;

import bootcamp.edu.crm.dto.User;
import bootcamp.edu.crm.dto.UserResponse;
import org.springframework.http.ResponseEntity;

public interface UserService {
    ResponseEntity create(User user);

    ResponseEntity<UserResponse> findById(Integer id);
}
