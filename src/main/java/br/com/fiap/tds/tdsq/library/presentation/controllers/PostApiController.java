package br.com.fiap.tds.tdsq.library.presentation.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.fiap.tds.tdsq.library.domainmodel.Post;
import br.com.fiap.tds.tdsq.library.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostApiController {

    private final PostService<Post, UUID> postService;

    @GetMapping
    public ResponseEntity<List<Post>> findAll() {
        return ResponseEntity.ok(postService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> findById(@PathVariable("id") UUID id) {
        Post post = postService.findById(id);
        if (post == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(post);
    }

    @PostMapping
    public ResponseEntity<Post> save(@RequestBody Post post) {
        Post newPost = postService.create(post);
        return new ResponseEntity<>(newPost, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> update(@PathVariable("id") UUID id, @RequestBody Post post) {
        if (!postService.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found");
        }

        post.setId(id);
        return new ResponseEntity<>(this.postService.create(post), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Post> partialUpdate(@PathVariable("id") UUID id, @RequestBody Post post) {
        try {
            Post updatePost = postService.partialUpdate(id, post);
            return new ResponseEntity<>(updatePost, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            log.error(e.getMessage(), e);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteById(@RequestBody UUID id) {
        if (!postService.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found");
        }

        postService.removeById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/removeObject")
    public ResponseEntity<Void> deleteByInstance(@RequestBody Post post) {
        if (!postService.existsById(post.getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found");
        }

        postService.removeByInstance(post);
        return ResponseEntity.noContent().build();
    }

}
