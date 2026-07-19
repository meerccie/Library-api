package com.github.meerccie.library_api.borrow.dto.request;

import jakarta.validation.constraints.NotBlank;


public record BorrowRequest(
    
    @NotBlank(message = "{borrow.membershipNumber.required}")
    String membershipNumber,
    
    @NotBlank(message = "{borrow.accessionNumber.required}")
    String accessionNumber
) {
}
