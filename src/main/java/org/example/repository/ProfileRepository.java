package org.example.repository;

import org.example.entity.Profile;

public interface ProfileRepository {
    String saveProfile(Long id, Profile profile);
    Profile findProfileByUserId(Long userId);
    String deleteProfileByUserId(Long userId);
}
