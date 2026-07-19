package com.github.meerccie.library_api.book.service.lookup;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.github.meerccie.library_api.book.entity.BookCopyEntity;
import com.github.meerccie.library_api.book.repository.BookCopyRepository;
import com.github.meerccie.library_api.common.constant.ErrorCode;
import com.github.meerccie.library_api.common.exception.ApiException;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BookCopyLookup {

    private final BookCopyRepository repository;

    public BookCopyEntity findByAccessionNumber(String accessionNumber) {
        return repository.findByAccessionNumber(accessionNumber)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book copy not found with accession number: " + accessionNumber));
    }
}