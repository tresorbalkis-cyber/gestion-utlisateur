package com.keyce.gestion_user.service;

import com.keyce.gestion_user.entity.User;
import java.util.List;

public interface UserService {

    List<User> getAllUser();

    User getById(Long id);

    User create(User user);

    User updateUser(User user, Long id);

    void delete(Long id);
}