package com.ironhack.blogsecurity.service;

import com.ironhack.blogsecurity.dto.PostRequest;
import com.ironhack.blogsecurity.exception.ResourceNotFoundException;
import com.ironhack.blogsecurity.model.Author;
import com.ironhack.blogsecurity.model.Post;
import com.ironhack.blogsecurity.repository.AuthorRepository;
import com.ironhack.blogsecurity.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final AuthorRepository authorRepository;

    public PostService(PostRepository postRepository, AuthorRepository authorRepository) {
        this.postRepository = postRepository;
        this.authorRepository = authorRepository;
    }

    public List<Post> getAll() {
        return postRepository.findAll();
    }

    public Post getById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", id));
    }

    public Post create(PostRequest request) {
        Author author = findAuthor(request.authorId());
        return postRepository.save(new Post(author, request.title(), request.post()));
    }

    public Post update(Long id, PostRequest request) {
        Post post = getById(id);
        post.setAuthor(findAuthor(request.authorId()));
        post.setTitle(request.title());
        post.setPost(request.post());
        return postRepository.save(post);
    }

    public void delete(Long id) {
        postRepository.delete(getById(id));
    }

    private Author findAuthor(Long authorId) {
        return authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author", authorId));
    }
}
