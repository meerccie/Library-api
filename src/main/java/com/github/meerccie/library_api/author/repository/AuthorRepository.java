package com.github.meerccie.library_api.author.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.meerccie.library_api.author.entity.AuthorEntity;

public interface AuthorRepository extends JpaRepository<AuthorEntity, Long>{
    
}
