package com.github.meerccie.library_api.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.meerccie.library_api.book.entity.BookCopyEntity;

import java.util.Optional;

public interface BookCopyRepository extends JpaRepository<BookCopyEntity, Long> {

    Optional<BookCopyEntity> findByAccessionNumber(String accessionNumber);
}