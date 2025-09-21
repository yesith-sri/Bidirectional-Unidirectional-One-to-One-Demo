package bootcamp.edu.crm.controller;

import bootcamp.edu.crm.dto.ProfileDto;
import bootcamp.edu.crm.service.Impl.ProfileService;
import bootcamp.edu.crm.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class ProfileController {

    private final ProfileService profileService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ProfileDto> save(@RequestBody ProfileDto profile) {
    return profileService.create(profile);
    }
}
