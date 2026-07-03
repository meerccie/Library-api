package com.github.meerccie.library_api.borrow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BorrowRequest(
    @NotNull
    @Positive(message = "{borrow.membershipNumber.required}")
    Long memberId,
    
    @NotBlank(message = "{borrow.accessionNumber.required}")
    String accessionNumber
) {
}
