package com.todocode.academy.secure_blog_api.controller;

import com.todocode.academy.secure_blog_api.model.Role;
import com.todocode.academy.secure_blog_api.service.RoleService;
import jakarta.persistence.Entity;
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
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    @GetMapping("/{id}")
    public ResponseEntity<Role> getById(@PathVariable Long id){
        Optional<Role> role = roleService.findById(id);
        return  role.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping()
    public ResponseEntity<List<Role>> getAll(){
        List<Role> roles = roleService.findAll();
        return roles.isEmpty()?ResponseEntity.noContent().build():ResponseEntity.ok(roles);
    }

    @PostMapping()
    public ResponseEntity<Role> save(@RequestBody Role role){
        Role newRole = roleService.save(role);
        return ResponseEntity.status(HttpStatus.CREATED).body(newRole);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        try {
            roleService.deleteById(id);
            return ResponseEntity.noContent().build();
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping()
    public ResponseEntity<Role> update(@RequestBody Role role){
        try {
            Role updatedRole = roleService.update(role);
            return ResponseEntity.ok(updatedRole);
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Role> partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        try {
            Role updatedRole = roleService.partialUpdate(id, updates);
            return ResponseEntity.ok(updatedRole);
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }
}
