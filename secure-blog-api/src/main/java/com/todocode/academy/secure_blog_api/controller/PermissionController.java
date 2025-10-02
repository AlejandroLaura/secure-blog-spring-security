package com.todocode.academy.secure_blog_api.controller;

import com.todocode.academy.secure_blog_api.model.Permission;
import com.todocode.academy.secure_blog_api.service.PermissionService;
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
@RequestMapping("/api/permissions")
public class PermissionController {

    private final PermissionService permissionService;

    @GetMapping("/{id}")
    public ResponseEntity<Permission> getById(@PathVariable Long id){
        Optional<Permission> permission = permissionService.findById(id);
        return permission.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping()
    public ResponseEntity<List<Permission>> getAll(){
        List<Permission> permissionsList = permissionService.findAll();
        return permissionsList.isEmpty()?ResponseEntity.noContent().build():ResponseEntity.ok(permissionsList);
    }

    @PostMapping()
    public ResponseEntity<Permission> create(@RequestBody Permission permission){
        Permission newPermission = permissionService.save(permission);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPermission);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        try {
            permissionService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e){
            return  ResponseEntity.notFound().build();
        }
    }

    @PutMapping()
    public ResponseEntity<Permission> update(@RequestBody Permission permission){
        try{
            Permission updatePermission = permissionService.update(permission);
            return ResponseEntity.ok(updatePermission);
        } catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Permission> update(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        try {
            Permission updatePermission = permissionService.partialUpdate(id, updates);
            return ResponseEntity.ok(updatePermission);
        }catch (RuntimeException e){
            return  ResponseEntity.notFound().build();
        }
    }
}
