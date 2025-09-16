package br.com.fiap.tds.tdsq.library.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.fiap.tds.tdsq.library.domainmodel.Post;
import br.com.fiap.tds.tdsq.library.domainmodel.repositories.PostRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService<Post, UUID> {

    private final PostRepository postRepository;

    @Override
    public List<Post> findAll() {
        return new ArrayList<>(postRepository.findAll());
    }

    @Override
    public Post findById(UUID id) {
        return postRepository.findById(id).orElse(null);
    }

    @Override
    public boolean existsById(UUID id) {
        return postRepository.existsById(id);
    }

    @Override
    public Post create(Post post) {
        return postRepository.save(post);
    }

    @Override
    public Post partialUpdate(UUID id, Post post) {
        if (postRepository.existsById(id)) {
            throw new IllegalArgumentException("Entity not found");
        }

        Post postFromDatabase = postRepository.findById(id).orElse(null);

        if (post.getTitle() != null && !postFromDatabase.getTitle().equals(post.getTitle()))
            postFromDatabase.setTitle(post.getTitle());

        if (post.getContent() != null && !postFromDatabase.getContent().equals(post.getContent()))
            postFromDatabase.setContent(post.getContent());

        return create(postFromDatabase);
    }

    @Override
    public void removeById(UUID id) {
        postRepository.deleteById(id);
    }

    @Override
    public void removeByInstance(Post post) {
        removeById(post.getId());
    }

}
