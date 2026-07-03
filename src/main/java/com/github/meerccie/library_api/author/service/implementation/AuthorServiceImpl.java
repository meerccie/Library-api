package com.github.meerccie.library_api.author.service.implementation;

import com.github.meerccie.library_api.author.dto.request.AuthorRequest;
import com.github.meerccie.library_api.author.dto.response.AuthorResponse;
import com.github.meerccie.library_api.author.entity.AuthorEntity;
import com.github.meerccie.library_api.author.mapper.AuthorMapper;
import com.github.meerccie.library_api.author.repository.AuthorRepository;
import com.github.meerccie.library_api.author.service.AuthorService;
import com.github.meerccie.library_api.author.service.lookup.AuthorLookup;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;
    private final AuthorLookup authorLookup;

    @Override
    @Transactional
    public AuthorResponse createAuthor(AuthorRequest request) {
        AuthorEntity entity = authorMapper.toEntity(request);
        AuthorEntity savedEntity = authorRepository.save(entity);
        return authorMapper.toResponse(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuthorResponse> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(authorMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AuthorResponse getAuthorById(Long id) {
        AuthorEntity entity = authorLookup.findAuthorEntityById(id);
        return authorMapper.toResponse(entity);
    }

    @Override
    @Transactional
    public AuthorResponse updateAuthor(Long id, AuthorRequest request) {
        AuthorEntity existingEntity = authorLookup.findAuthorEntityById(id);
        
        authorMapper.updateEntity(request, existingEntity);
        AuthorEntity updatedEntity = authorRepository.save(existingEntity);
        return authorMapper.toResponse(updatedEntity);
    }

    @Override
    @Transactional
    public void deleteAuthor(Long id) {
        AuthorEntity entity = authorLookup.findAuthorEntityById(id);
        authorRepository.delete(entity);
    }
}