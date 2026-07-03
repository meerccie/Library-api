package com.github.meerccie.library_api.borrow.mapper;

import com.github.meerccie.library_api.book.entity.BookCopyEntity;
import com.github.meerccie.library_api.borrow.dto.response.BorrowResponse;
import com.github.meerccie.library_api.borrow.entity.BorrowEntity;
import com.github.meerccie.library_api.common.constant.BorrowStatus;
import com.github.meerccie.library_api.member.entity.MemberEntity;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class BorrowMapper {

    public BorrowEntity toEntity(MemberEntity member, BookCopyEntity bookCopy) {
        return BorrowEntity.builder()
                .member(member)
                .bookCopy(bookCopy)
                .borrowDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(14))
                .status(BorrowStatus.BORROWED)
                .build();
    }

    public BorrowResponse toResponse(BorrowEntity borrow) {
        return new BorrowResponse(
                borrow.getId(),
                borrow.getMember().getId(),
                borrow.getMember().getFullName(),
                borrow.getBookCopy().getBook().getId(),
                borrow.getBookCopy().getBook().getTitle(),
                borrow.getBookCopy().getAccessionNumber(),
                borrow.getBorrowDate(),
                borrow.getDueDate(),
                borrow.getStatus()
        );
    }
}