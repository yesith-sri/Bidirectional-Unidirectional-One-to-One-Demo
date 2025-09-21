package bootcamp.edu.crm.controller;


import bootcamp.edu.crm.dto.User;
import bootcamp.edu.crm.dto.UserResponse;
import bootcamp.edu.crm.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<User> create(@RequestBody User user ) {
        return userService.create(user);
    }

    @GetMapping("/by-id/{id}")
    public ResponseEntity<UserResponse> findById(@PathVariable  Integer id , HttpServletRequest httpServletRequest) {
        return userService.findById(id);
    }
}
