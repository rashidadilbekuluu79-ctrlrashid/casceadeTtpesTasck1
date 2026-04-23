package org.example.service.serviceImpl;

import org.example.entity.Profile;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.example.repository.repositoryImpl.UserImpl;
import org.example.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository = new UserImpl();
    @Override
    public String saveUser(User user) {
        return userRepository.saveUser(user);
    }

    @Override
    public User findUserById(Long id) {
        return userRepository.findUserById(id);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.getAllUser();
    }

    @Override
    public String updateUserProfile(Long userId, Profile profile) {
        return userRepository.updateUserProfile(userId, profile);
    }

    @Override
    public String deleteUser(Long id) {
        return userRepository.deleteUser(id);
    }
}
