package com.github.meerccie.library_api.author.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AuthorRequest(
    @NotBlank(message = "{author.firstname.required}")
    String firstName,

    @NotBlank(message = "{author.lastname.required}")
    String lastName,

    @NotBlank(message = "{author.email.required}")
    @Email(message = "{author.email.invalid}")
    String email
){
}