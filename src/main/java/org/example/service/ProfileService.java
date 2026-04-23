package org.example.service;

import org.example.entity.Profile;

public interface ProfileService {
    String saveProfile(Long id, Profile profile);
    Profile findProfileByUserId(Long userId);
    String deleteProfileByUserId(Long userId);
}
