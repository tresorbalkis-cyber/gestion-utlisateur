package com.keyce.gestion_user.service;

import com.keyce.gestion_user.entity.User;
import com.keyce.gestion_user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Afficher tous les users
    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    // Chercher user par id
    @Override
    public User getById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Ajouter user
    @Override
    public User create(User user) {
        return userRepository.save(user);
    }

    // Modifier user
    @Override
    public User updateUser(User user, Long id) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser != null) {
            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());
            existingUser.setPassword(user.getPassword());

            return userRepository.save(existingUser);
        }

        return null;
    }

    // Supprimer user
    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}