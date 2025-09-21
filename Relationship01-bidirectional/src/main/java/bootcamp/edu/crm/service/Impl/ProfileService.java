package bootcamp.edu.crm.service.Impl;

import bootcamp.edu.crm.dto.ProfileDto;
import bootcamp.edu.crm.entity.ProfileEntity;
import bootcamp.edu.crm.repositary.ProfileRepositary;
import bootcamp.edu.crm.service.Profile;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService implements Profile {

    private final ProfileRepositary profileRepositary;

    @Override
    public ResponseEntity<ProfileDto> create(ProfileDto profile) {
        ProfileEntity profileEntity = new ProfileEntity();
        profileEntity.setProfilepicurl(profile.getProfilepicurl());

        ProfileEntity save = profileRepositary.save(profileEntity);
        profile.setId(save.getId());
        return ResponseEntity.ok(profile);
    }
}
