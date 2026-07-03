package com.github.meerccie.library_api.borrow.service;

import com.github.meerccie.library_api.borrow.dto.request.BorrowRequest;
import com.github.meerccie.library_api.borrow.dto.response.BorrowResponse;

public interface BorrowService {
    
    BorrowResponse borrowBook(BorrowRequest request);
}