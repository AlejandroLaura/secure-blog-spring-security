package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.Role;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface RoleService {

    Optional<Role> findById(Long id);
    List<Role> findAll();
    Role save(Role role);
    void deleteById(Long id);
    Role update(Role role);
    Role partialUpdate(Long id, Map<String, Object> updates);
}
