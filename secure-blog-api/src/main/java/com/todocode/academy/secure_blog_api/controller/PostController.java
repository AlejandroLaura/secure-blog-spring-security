package com.todocode.academy.secure_blog_api.controller;

import com.todocode.academy.secure_blog_api.model.Post;
import com.todocode.academy.secure_blog_api.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@PreAuthorize("denyAll()")
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {
    //Inyeccion de dependencia mediante constructor (@RequiredArgsConstructor
    private final PostService postService;

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('READ')")
    public ResponseEntity<Post> getById(@PathVariable Long id){
        Optional<Post> post = postService.findById(id);
        return post.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping()
    @PreAuthorize("hasAuthority('READ')")
    public ResponseEntity<List<Post>> getAll(){
        List<Post> postList = postService.findAll();
        return postList.isEmpty()?ResponseEntity.noContent().build():ResponseEntity.ok(postList);
    }

    @PostMapping()
    @PreAuthorize("hasAuthority('CREATE')")
    public ResponseEntity<Post> save(@RequestBody Post post){
        Post newPost = postService.save(post);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPost);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'MODERATOR')")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        try {
            postService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping()
    @PreAuthorize("hasAnyRole('ADMIN', 'AUTHOR')")
    public ResponseEntity<Post> update(@RequestBody Post post){
        try {
            Post updatedPost = postService.update(post);
            return ResponseEntity.ok(updatedPost);
        } catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AUTHOR')")
    public ResponseEntity<Post> update(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        try {
            Post updatedPost = postService.partialUpdate(id, updates);
            return ResponseEntity.ok(updatedPost);
        } catch (RuntimeException e){
            return  ResponseEntity.notFound().build();
        }
    }
}
