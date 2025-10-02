package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.Permission;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface PermissionService {

    Optional<Permission> findById(Long id);
    List<Permission> findAll();
    Permission save(Permission permission);
    void deleteById(Long id);
    Permission update(Permission permission);
    Permission partialUpdate(Long id, Map<String, Object> updates);
}
