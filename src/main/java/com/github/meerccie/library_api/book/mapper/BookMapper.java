package com.github.meerccie.library_api.book.mapper;

import org.springframework.stereotype.Component;

import com.github.meerccie.library_api.book.dto.request.BookRequest;
import com.github.meerccie.library_api.book.dto.response.BookResponse;
import com.github.meerccie.library_api.book.entity.BookEntity;

@Component
public class BookMapper {

    public BookEntity toEntity(BookRequest request) {
        return BookEntity.builder()
                .title(request.title())
                .bookCode(request.bookCode())
                .publishedYear(request.publishedYear())
                .build();
    }

    public BookResponse toResponse(BookEntity entity) {
        return new BookResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getAuthor().getFullName(),
                entity.getBookCode(),
                entity.getPublishedYear()
        );
    }

    public void updateEntity(BookRequest request, BookEntity entity) {
        entity.setTitle(request.title());
        entity.setBookCode(request.bookCode());
        entity.setPublishedYear(request.publishedYear());
    }
}