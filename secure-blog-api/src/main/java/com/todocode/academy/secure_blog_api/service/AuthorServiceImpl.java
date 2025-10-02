package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.Author;
import com.todocode.academy.secure_blog_api.model.Post;
import com.todocode.academy.secure_blog_api.reposiroty.AuthorRepository;
import com.todocode.academy.secure_blog_api.reposiroty.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final PostRepository postRepository;

    @Override
    public Optional<Author> findById(Long id) {

        return authorRepository.findById(id);
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public List<Post> findPostsByAuthorId(Long id) {
        //Verificamos si el author existe sino arroja una exepcion
        Author existingAuthor = this.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id" + id));

        //filtramos solo los que tengan el mismo id de autor

        /* esto con pura logica haciendo toda en memoria
        //Traemos todos los post de la base de datos
                List<Post> allPosts = postRepository.findAll();
        return allPosts.stream()
                .filter(post -> post.getAuthor().getId().equals(id))
                .collect(Collectors.toList());
        */
        //ahora la logica la hacemos en base de datos con una Query

        return postRepository.findPostsByAuthorId(existingAuthor.getId());

    }

    @Override
    public Author save(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public void deleteById(Long id) {
        Author existingAuthor = this.findById(id)
                .orElseThrow(() -> new RuntimeException(("Author not found with id " + id)));
        authorRepository.deleteById(id);
    }

    @Override
    public Author update(Author author) {
        //chequeamos si el author existe y lo traemos
        Author existingAuthor = this.findById(author.getId())
                .orElseThrow(() -> new RuntimeException("Author not found with id " + author.getId()));
        //seteamos los campos
        existingAuthor.setName(author.getName());
        existingAuthor.setBio(author.getBio());

        return this.save(existingAuthor);
    }

    @Override
    public Author partialUpdate(Long id, Map<String, Object> updates) {
        //chequeamos y traemos el author sino lanzamos una exepcion
        Author existingAuthor = this.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id" + id));
        //seteamos
        updates.forEach((campo, valor) -> {
            switch (campo){
                case "name":
                    existingAuthor.setName((String) valor);
                    break;
                case "bio":
                    existingAuthor.setBio((String) valor);
                    break;
            }
        });
        return this.save(existingAuthor);
    }
}
