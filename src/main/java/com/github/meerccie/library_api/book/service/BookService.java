package com.github.meerccie.library_api.book.service;

import com.github.meerccie.library_api.book.dto.request.BookRequest;
import com.github.meerccie.library_api.book.dto.response.BookResponse;

import java.util.List;

public interface BookService {
    
    BookResponse addBook(BookRequest request);

    List<BookResponse> getAllBooks();

    BookResponse getBookById(Long id);
    
    BookResponse getBookByBookCode(String bookCode);

    BookResponse updateBook(Long id, BookRequest updatedBook);

    void deleteBook(Long id);
}