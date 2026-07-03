package com.github.meerccie.library_api.author.service.lookup;

import com.github.meerccie.library_api.author.entity.AuthorEntity;
import com.github.meerccie.library_api.author.repository.AuthorRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthorLookup {

    private final AuthorRepository authorRepository;

    public AuthorEntity findAuthorEntityById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author not found with id: " + id));
    }
}