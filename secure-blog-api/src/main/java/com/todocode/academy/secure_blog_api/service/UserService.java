package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.UserSec;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface UserService {

    Optional<UserSec> findById(Long id);
    List<UserSec> findAll();
    UserSec save(UserSec userSec);
    void deleteById(Long id);
    UserSec update(UserSec userSec);
    UserSec partialUpdate(Long id, Map<String, Object> updates);
    String encriptPassword(String password);
}
