package com.github.meerccie.library_api.book.service.lookup;

import com.github.meerccie.library_api.book.entity.BookCopyEntity;
import com.github.meerccie.library_api.book.repository.BookCopyRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookCopyLookup {

    private final BookCopyRepository repository;

    public BookCopyEntity findByAccessionNumber(String accessionNumber) {

        return repository.findByAccessionNumber(accessionNumber)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Book copy not found: " + accessionNumber));
    }
}