package com.github.meerccie.library_api.borrow.service.lookup;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.github.meerccie.library_api.borrow.entity.BorrowEntity;
import com.github.meerccie.library_api.borrow.repository.BorrowRepository;
import com.github.meerccie.library_api.common.constant.BorrowStatus;
import com.github.meerccie.library_api.common.constant.ErrorCode;
import com.github.meerccie.library_api.common.exception.ApiException;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BorrowLookup {

    private final BorrowRepository borrowRepository;

    public BorrowEntity findBorrowEntityById(Long id) {
        return borrowRepository.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Borrow record not found with id: " + id));
    }

    public List<BorrowEntity> findBorrowsByMembershipNumber(String membershipNumber) {
        List<BorrowEntity> borrows = borrowRepository.findByMemberMembershipNumber(membershipNumber);

        if (borrows.isEmpty()) {
            throw new ApiException(
                    HttpStatus.NOT_FOUND,
                    ErrorCode.RESOURCE_NOT_FOUND,
                    "No borrow records found for membership number: " + membershipNumber);
        }

        return borrows;
    }

    public List<BorrowEntity> findActiveBorrows() {
        return borrowRepository.findByStatus(BorrowStatus.BORROWED);
    }

    public void validateExists(Long id) {
        if (!borrowRepository.existsById(id)) {
            throw new ApiException(
                    HttpStatus.NOT_FOUND,
                    ErrorCode.RESOURCE_NOT_FOUND,
                    "Borrow record not found with id: " + id);
        }
    }
}