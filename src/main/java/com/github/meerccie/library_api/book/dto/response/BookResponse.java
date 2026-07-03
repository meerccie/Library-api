package com.github.meerccie.library_api.book.dto.response;

public record BookResponse(
    
    Long id,
    String title,
    String author,
    String bookCode,
    int publishedYear
){

}