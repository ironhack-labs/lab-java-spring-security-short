package com.ironhack.blogsecurity.repository;

import com.ironhack.blogsecurity.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

    boolean existsByAuthorId(Long authorId);
}
