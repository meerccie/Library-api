package com.github.meerccie.library_api.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.meerccie.library_api.book.entity.BookEntity;

import java.util.Optional;

public interface BookRepository extends JpaRepository<BookEntity, Long>{
    
    Optional<BookEntity> findByBookCode(String bookCode);
}