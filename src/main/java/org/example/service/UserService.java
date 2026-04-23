package org.example.service;

import org.example.entity.Profile;
import org.example.entity.User;

import java.util.List;

public interface UserService {
    String saveUser(User user);
    User findUserById(Long id);
    List<User> getAllUser();
    String updateUserProfile(Long userId, Profile profile);
    String deleteUser(Long id);
}
