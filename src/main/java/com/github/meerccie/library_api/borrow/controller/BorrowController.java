package com.github.meerccie.library_api.borrow.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
        BorrowResponse response = borrowService.borrowBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{borrowId}/return")
    public ResponseEntity<BorrowResponse> returnBook(@PathVariable Long borrowId) {
        BorrowResponse response = borrowService.returnBook(borrowId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{borrowId}")
    public ResponseEntity<BorrowResponse> getBorrowById(@PathVariable Long borrowId) {
        return ResponseEntity.ok(borrowService.getBorrowById(borrowId));
    }

    @GetMapping
    public ResponseEntity<List<BorrowResponse>> getAllBorrows() {
        return ResponseEntity.ok(borrowService.getAllBorrows());
    }

    @GetMapping("/member/{membershipNumber}")
    public ResponseEntity<List<BorrowResponse>> getBorrowsByMember(@PathVariable String membershipNumber) {
        return ResponseEntity.ok(borrowService.getBorrowsByMembershipNumber(membershipNumber));
    }

    @GetMapping("/active")
    public ResponseEntity<List<BorrowResponse>> getActiveBorrows() {
        return ResponseEntity.ok(borrowService.getActiveBorrows());
    }
}