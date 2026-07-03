package com.github.meerccie.library_api.book.service.lookup;

import org.springframework.stereotype.Component;

import com.github.meerccie.library_api.book.entity.BookEntity;
import com.github.meerccie.library_api.book.repository.BookRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BookLookup {

    private final BookRepository bookRepository;
    
    public BookEntity findBookEntityById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));
    }

    public BookEntity findBookEntityByBookCode(String bookCode) {
        return bookRepository.findByBookCode(bookCode)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with code: " + bookCode));
    }
}