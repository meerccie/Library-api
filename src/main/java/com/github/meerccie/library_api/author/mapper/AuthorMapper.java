package com.github.meerccie.library_api.author.mapper;

import org.springframework.stereotype.Component;

import com.github.meerccie.library_api.author.dto.request.AuthorRequest;
import com.github.meerccie.library_api.author.dto.response.AuthorResponse;
import com.github.meerccie.library_api.author.entity.AuthorEntity;

@Component
public class AuthorMapper {

    public AuthorEntity toEntity(AuthorRequest request) {
        return AuthorEntity.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .build();
    }

    public AuthorResponse toResponse(AuthorEntity entity) {
        return new AuthorResponse(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getFullName(),
                entity.getEmail()
        );
    }

    public void updateEntity(AuthorRequest request, AuthorEntity entity) {
        entity.setFirstName(request.firstName());
        entity.setLastName(request.lastName());
        entity.setEmail(request.email());
    }
}