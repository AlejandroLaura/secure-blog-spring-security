package com.todocode.academy.secure_blog_api.controller;

import com.todocode.academy.secure_blog_api.model.UserSec;
import com.todocode.academy.secure_blog_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserSec> getById(@PathVariable Long id){
        Optional<UserSec> user = userService.findById(id);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping()
    public ResponseEntity<List<UserSec>> getAll(){
        List<UserSec> users = userService.findAll();
        return users.isEmpty()?ResponseEntity.noContent().build():ResponseEntity.ok(users);
    }

    @PostMapping()
    public ResponseEntity<UserSec> save(@RequestBody UserSec user){
        UserSec newUser = userService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        try {
            userService.deleteById(id);
            return ResponseEntity.noContent().build();
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping()
    public ResponseEntity<UserSec> update(@RequestBody UserSec user){
        try {
            UserSec updatedUser= userService.update(user);
            return ResponseEntity.ok(updatedUser);
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserSec> partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        try {
            UserSec updatedUser = userService.partialUpdate(id, updates);
            return ResponseEntity.ok(updatedUser);
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }
}
