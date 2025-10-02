package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.Post;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface PostService {

    Optional<Post> findById(Long id);
    List<Post> findAll();
    Post save(Post post);
    void deleteById(Long id);
    Post update(Post post);
    Post partialUpdate(Long id, Map<String, Object> updates);
}
