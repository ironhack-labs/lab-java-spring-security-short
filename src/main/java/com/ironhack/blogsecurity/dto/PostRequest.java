package com.ironhack.blogsecurity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PostRequest(
        @NotNull(message = "authorId is required") Long authorId,
        @NotBlank(message = "Title must not be blank") String title,
        @NotBlank(message = "Post must not be blank") String post) {
}
