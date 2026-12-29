package com.ironhack.blogsecurity.config;

import com.ironhack.blogsecurity.model.Author;
import com.ironhack.blogsecurity.model.Post;
import com.ironhack.blogsecurity.repository.AuthorRepository;
import com.ironhack.blogsecurity.repository.PostRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/** Seeds the author and post tables with the data given in the lab. */
@Component
public class DataLoader implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final PostRepository postRepository;

    public DataLoader(AuthorRepository authorRepository, PostRepository postRepository) {
        this.authorRepository = authorRepository;
        this.postRepository = postRepository;
    }

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) {
            return;
        }

        List<Author> authors = authorRepository.saveAll(List.of(
                new Author("Aiko Tanaka"),
                new Author("Jonas Schmidt"),
                new Author("Cas Van Dijk")));

        Author aiko = authors.get(0);
        Author jonas = authors.get(1);

        postRepository.saveAll(List.of(
                new Post(aiko, "Boost Your Productivity with 10 Easy Tips",
                        "Productivity - we all want it but it seems hard to get. These ten tips make it easier."),
                new Post(aiko, "How to Focus",
                        "Do you ever sit down to work and find yourself checking your phone every few minutes?"),
                new Post(jonas, "Learn to Speed Read in 30 Days",
                        "Knowledge, not ability, is the great determiner of how fast you can read.")));
    }
}
