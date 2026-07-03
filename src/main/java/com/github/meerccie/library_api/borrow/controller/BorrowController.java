package com.github.meerccie.library_api.borrow.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.meerccie.library_api.borrow.dto.request.BorrowRequest;
import com.github.meerccie.library_api.borrow.dto.response.BorrowResponse;
import com.github.meerccie.library_api.borrow.service.BorrowService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService; 

    @PostMapping
    public ResponseEntity<BorrowResponse> borrowBook(@Valid @RequestBody BorrowRequest request) {
        borrowService.borrowBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}