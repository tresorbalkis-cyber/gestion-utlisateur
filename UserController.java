package com.keyce.gestion_user.controller;

import com.keyce.gestion_user.entity.User;
import com.keyce.gestion_user.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Ajouter user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.create(user);
    }

    // Afficher tous les users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUser();
    }

    // Afficher un user par id
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getById(id);
    }

    // Modifier user
    @PutMapping("/{id}")
    public User updateUser(@RequestBody User user, @PathVariable Long id) {
        return userService.updateUser(user, id);
    }

    // Supprimer user
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.delete(id);
    }
}