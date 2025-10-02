package com.todocode.academy.secure_blog_api.controller;

import com.todocode.academy.secure_blog_api.model.Author;
import com.todocode.academy.secure_blog_api.model.Post;
import com.todocode.academy.secure_blog_api.service.AuthorService;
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
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping("/{id}")
    //@PreAuthorize("hasAuthority('READ')")
    public ResponseEntity<Author> getById(@PathVariable Long id){
        Optional<Author> author = authorService.findById(id);
        return author.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping()
    //@PreAuthorize("hasAuthority('READ')")
    public ResponseEntity<List<Author>> getAll(){
        List<Author> authorsList = authorService.findAll();
        return authorsList.isEmpty()?ResponseEntity.noContent().build():ResponseEntity.ok(authorsList);
    }

    @GetMapping("/{id}/posts")
    //@PreAuthorize("hasAuthority('READ')")
    public ResponseEntity<List<Post>> getPostsByAuthorId(@PathVariable Long id){
        List<Post> postsList = authorService.findPostsByAuthorId(id);
        return postsList.isEmpty()?ResponseEntity.noContent().build():ResponseEntity.ok(postsList);
    }

    @PostMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Author> create(@RequestBody Author author){
        Author newAuthor = authorService.save(author);
        return ResponseEntity.status(HttpStatus.CREATED).body(newAuthor);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        try {
            authorService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }

    }

    @PutMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Author> update(@RequestBody Author author){
        try {
            Author updateAuthor = authorService.update(author);
            return ResponseEntity.ok(updateAuthor);
        } catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Author> partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        try {
            Author updateAuthor = authorService.partialUpdate(id, updates);
            return ResponseEntity.ok(updateAuthor);
        }catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }


}
