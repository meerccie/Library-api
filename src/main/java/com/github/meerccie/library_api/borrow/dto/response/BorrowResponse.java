package com.github.meerccie.library_api.borrow.dto.response;

import java.time.LocalDate;

import com.github.meerccie.library_api.common.constant.BorrowStatus;

public record BorrowResponse(

        Long id,
        String membershipNumber,
        String memberName,
        String bookCode,
        String bookTitle,
        String accessionNumber,
        LocalDate borrowDate,
        LocalDate dueDate,
        BorrowStatus status

) {
}