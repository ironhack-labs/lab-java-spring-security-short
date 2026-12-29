package com.ironhack.blogsecurity.repository;

import com.ironhack.blogsecurity.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
