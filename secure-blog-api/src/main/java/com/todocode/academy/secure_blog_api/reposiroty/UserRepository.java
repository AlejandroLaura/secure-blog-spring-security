package com.todocode.academy.secure_blog_api.reposiroty;

import com.todocode.academy.secure_blog_api.model.UserSec;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserSec, Long> {
    Optional<UserSec> findByUsername(String username);
    Optional<UserSec> findByEmail(String email);
}
