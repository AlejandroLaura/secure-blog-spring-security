package com.todocode.academy.secure_blog_api.service;

import com.todocode.academy.secure_blog_api.model.Author;
import com.todocode.academy.secure_blog_api.model.Post;
import com.todocode.academy.secure_blog_api.reposiroty.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final AuthorService authorService;

    @Override
    public Optional<Post> findById(Long id) {

        return postRepository.findById(id);
    }

    @Override
    public List<Post> findAll() {
        return postRepository.findAll();
    }

    @Override
    public Post save(Post post) {
        //por si el cliente no manda la fecha la creamos en la logica antes de ser guardada en la base de datos
        post.setCreatedAt(LocalDateTime.now());

        return postRepository.save(post);
    }

    @Override
    public void deleteById(Long id) {
        Post existingPost = this.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id" + id));
        postRepository.deleteById(id);
    }

    @Override
    public Post update(Post post) {
        //Buscar si existe el post, si no -> exeption
        Post existingPost = this.findById(post.getId())
                .orElseThrow(() -> new RuntimeException("Post not found with id " + post.getId()));

        /*  Copia todas las propiedades excepto id y fechas usando BeanUtils(spring)
        BeanUtils.copyProperties(post, existingPost, "id", "createdAt", "updatedAt");*/
        //actualizamos los campos
        existingPost.setTitle(post.getTitle());
        existingPost.setContent(post.getContent());
        existingPost.setAuthor(post.getAuthor());

        //setamos de forma logica la fecha de la actualizacion
        existingPost.setUpdatedAt(LocalDateTime.now());
        return this.save(existingPost);
    }

    @Override
    public Post partialUpdate(Long id, Map<String, Object> updates) {
        //Buscar si existe el post, si no -> Exception
        Post existingPost = this.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id" + id));
        //recorrer los campos a actualizar
        updates.forEach((campo, valor) -> {
            switch (campo) {
                case "title":
                    existingPost.setTitle((String) valor);
                    break;
                case "content":
                    existingPost.setContent((String) valor);
                    break;
                case "author":
                    Map<String, Object> authorMap = (Map<String, Object>) valor;
                    Long author_id = ((Number) authorMap.get("id")).longValue();
                    Author author = authorService.findById(author_id)
                            .orElseThrow(() -> new RuntimeException("Author not found with id" + author_id));
                    existingPost.setAuthor(author);
                    break;
            }
        });
        return this.save(existingPost);
    }
}
