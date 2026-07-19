package com.github.meerccie.library_api.author.service.lookup;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.github.meerccie.library_api.author.entity.AuthorEntity;
import com.github.meerccie.library_api.author.repository.AuthorRepository;
import com.github.meerccie.library_api.common.constant.ErrorCode;
import com.github.meerccie.library_api.common.exception.ApiException;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthorLookup {

    private final AuthorRepository authorRepository;

    public AuthorEntity findAuthorEntityById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Author not found with id: " + id));
    }
}