package com.github.meerccie.library_api.author.service;

import com.github.meerccie.library_api.author.dto.request.AuthorRequest;
import com.github.meerccie.library_api.author.dto.response.AuthorResponse;

import java.util.List;

public interface AuthorService {

    AuthorResponse createAuthor(AuthorRequest request);

    List<AuthorResponse> getAllAuthors();

    AuthorResponse getAuthorById(Long id);

    AuthorResponse updateAuthor(Long id, AuthorRequest request);
    
    void deleteAuthor(Long id);
}