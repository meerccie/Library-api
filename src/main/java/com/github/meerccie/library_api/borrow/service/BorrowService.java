package com.github.meerccie.library_api.borrow.service;


import java.util.List;

import com.github.meerccie.library_api.borrow.dto.request.BorrowRequest;
import com.github.meerccie.library_api.borrow.dto.response.BorrowResponse;

public interface BorrowService {
    
    BorrowResponse borrowBook(BorrowRequest request);

    BorrowResponse returnBook(Long borrowId);

    // Retrieve a borrow transaction by ID
    BorrowResponse getBorrowById(Long borrowId);

    // Retrieve all borrow transactions
    List<BorrowResponse> getAllBorrows();

    // Retrieve all borrow transactions of a member
    List<BorrowResponse> getBorrowsByMembershipNumber(String membershipNumber);

    // Retrieve all currently active borrows
    List<BorrowResponse> getActiveBorrows();
}