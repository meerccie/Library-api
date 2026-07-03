package com.github.meerccie.library_api.member.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record MemberRequest(

    @NotBlank(message = "{member.firstName.required}")
    String firstName,

    @NotBlank(message = "{member.lastName.required}")
    String lastName,

    @NotBlank(message = "{member.email.required}")
    @Email(message = "{member.email.invalid}")
    String email,

    @NotBlank(message = "{member.membershipNumber.required}")
    String membershipNumber
) {
}