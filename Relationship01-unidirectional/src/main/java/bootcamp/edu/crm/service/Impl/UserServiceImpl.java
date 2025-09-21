package bootcamp.edu.crm.service.Impl;


import bootcamp.edu.crm.dto.ProfileDto;
import bootcamp.edu.crm.dto.User;
import bootcamp.edu.crm.dto.UserResponse;
import bootcamp.edu.crm.entity.ProfileEntity;
import bootcamp.edu.crm.entity.UserEntity;
import bootcamp.edu.crm.repositary.ProfileRepositary;
import bootcamp.edu.crm.repositary.UserRepositary;
import bootcamp.edu.crm.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final ProfileRepositary profileRepositary;
    private final UserRepositary userRepositary;
    private final ObjectMapper objectMapper;

    @Override
    public ResponseEntity create(User user) {
        UserEntity userEntity = new UserEntity();

        userEntity.setName(user.getName());
        userEntity.setEmail(user.getEmail());

        Optional<ProfileEntity> byId = profileRepositary.findById(user.getProfileid());
        byId.ifPresent(userEntity::setProfile);
        UserEntity save = userRepositary.save(userEntity);

        return ResponseEntity.ok(save);
    }

    @Override
    public ResponseEntity<UserResponse> findById(Integer id) {
        UserEntity byId = userRepositary.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        ProfileDto profileDto = objectMapper.convertValue(byId.getProfile(), ProfileDto.class);

        return ResponseEntity.ok(UserResponse.builder().
                id(byId.getId()).
                email(byId.getEmail()).
                name(byId.getName()).
                profileid(profileDto).build());

    }
}
