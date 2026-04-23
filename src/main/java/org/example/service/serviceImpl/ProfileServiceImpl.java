package org.example.service.serviceImpl;

import org.example.entity.Profile;
import org.example.repository.ProfileRepository;
import org.example.repository.repositoryImpl.ProfileImpl;
import org.example.service.ProfileService;

public class ProfileServiceImpl implements ProfileService {
    private final ProfileRepository profileRepository = new ProfileImpl();
    @Override
    public String saveProfile(Long id, Profile profile) {
        return profileRepository.saveProfile(id, profile);
    }

    @Override
    public Profile findProfileByUserId(Long userId) {
        return profileRepository.findProfileByUserId(userId);
    }

    @Override
    public String deleteProfileByUserId(Long userId) {
        return profileRepository.deleteProfileByUserId(userId);
    }
}
