package com.github.meerccie.library_api.book.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookRequest(
    @NotBlank(message = "{book.title.required}")
    String title,

    @NotNull(message = "{book.author.required}")
    @Positive(message = "{book.author.invalid}")
    Long authorId,

    @NotBlank(message = "{book.code.required}")
    String bookCode,

    @Min(value = 1900, message = "{book.year.invalid}")
    int publishedYear,

    @Min(value = 0, message = "{book.copies.invalid}")
    int totalCopies
){
}