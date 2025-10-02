package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.Author;
import com.todocode.academy.secure_blog_api.model.Post;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface AuthorService {

    Optional<Author> findById(Long id);
    List<Author> findAll();
    List<Post> findPostsByAuthorId(Long id);
    Author save(Author author);
    void deleteById(Long id);
    Author update(Author author);
    Author partialUpdate(Long id, Map<String, Object> updates);
}
