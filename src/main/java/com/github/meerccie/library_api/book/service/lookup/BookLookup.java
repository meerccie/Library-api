package com.github.meerccie.library_api.book.service.lookup;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.github.meerccie.library_api.book.entity.BookEntity;
import com.github.meerccie.library_api.book.repository.BookRepository;
import com.github.meerccie.library_api.common.constant.ErrorCode;
import com.github.meerccie.library_api.common.exception.ApiException;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BookLookup {

    private final BookRepository bookRepository;

    public BookEntity findBookEntityById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book not found with id: " + id));
    }

    public BookEntity findBookEntityByBookCode(String bookCode) {
        return bookRepository.findByBookCode(bookCode)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book not found with code: " + bookCode));
    }
}