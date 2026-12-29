package com.ironhack.blogsecurity.service;

import com.ironhack.blogsecurity.dto.AuthorRequest;
import com.ironhack.blogsecurity.exception.ConflictException;
import com.ironhack.blogsecurity.exception.ResourceNotFoundException;
import com.ironhack.blogsecurity.model.Author;
import com.ironhack.blogsecurity.repository.AuthorRepository;
import com.ironhack.blogsecurity.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final PostRepository postRepository;

    public AuthorService(AuthorRepository authorRepository, PostRepository postRepository) {
        this.authorRepository = authorRepository;
        this.postRepository = postRepository;
    }

    public List<Author> getAll() {
        return authorRepository.findAll();
    }

    public Author getById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author", id));
    }

    public Author create(AuthorRequest request) {
        return authorRepository.save(new Author(request.name()));
    }

    public Author update(Long id, AuthorRequest request) {
        Author author = getById(id);
        author.setName(request.name());
        return authorRepository.save(author);
    }

    public void delete(Long id) {
        Author author = getById(id);
        if (postRepository.existsByAuthorId(id)) {
            throw new ConflictException("Author " + id + " still has posts. Delete the posts first");
        }
        authorRepository.delete(author);
    }
}
