package com.github.meerccie.library_api.book.service.implementation;

import com.github.meerccie.library_api.author.service.lookup.AuthorLookup;
import com.github.meerccie.library_api.book.dto.request.BookRequest;
import com.github.meerccie.library_api.book.dto.response.BookResponse;
import com.github.meerccie.library_api.book.entity.BookEntity;
import com.github.meerccie.library_api.book.mapper.BookMapper;
import com.github.meerccie.library_api.book.repository.BookRepository;
import com.github.meerccie.library_api.book.service.BookService;
import com.github.meerccie.library_api.book.service.lookup.BookLookup;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    private final BookLookup bookLookup;
    private final AuthorLookup authorLookup;

    @Override
    public BookResponse addBook(BookRequest request) {
    BookEntity book = bookMapper.toEntity(request);
    book.setAuthor(authorLookup.findAuthorEntityById(request.authorId()));
    BookEntity saved = bookRepository.save(book);
    return bookMapper.toResponse(saved);
    }

    @Override
    public List<BookResponse> getAllBooks() {
    return bookRepository.findAll()
            .stream()
            .map(bookMapper::toResponse)
            .toList();
    }

    @Override
    public BookResponse getBookById(Long id) {
    return bookMapper.toResponse(bookLookup.findBookEntityById(id));
    }

    @Override
    public BookResponse getBookByBookCode(String bookCode) {
    return bookMapper.toResponse(
            bookLookup.findBookEntityByBookCode(bookCode)
    );
    } 

    @Override
    public BookResponse updateBook(Long id, BookRequest request) {
    BookEntity existing = bookLookup.findBookEntityById(id);
    bookMapper.updateEntity(request, existing);
    existing.setAuthor(authorLookup.findAuthorEntityById(request.authorId()));
    BookEntity updated = bookRepository.save(existing);
    return bookMapper.toResponse(updated);
    }

    @Override
    public void deleteBook(Long id) {
    BookEntity entity = bookLookup.findBookEntityById(id);
    bookRepository.delete(entity);
}
}