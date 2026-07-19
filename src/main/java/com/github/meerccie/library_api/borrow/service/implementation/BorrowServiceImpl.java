package com.github.meerccie.library_api.borrow.service.implementation;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.github.meerccie.library_api.book.entity.BookCopyEntity;
import com.github.meerccie.library_api.book.service.lookup.BookCopyLookup;
import com.github.meerccie.library_api.borrow.dto.request.BorrowRequest;
import com.github.meerccie.library_api.borrow.dto.response.BorrowResponse;
import com.github.meerccie.library_api.borrow.entity.BorrowEntity;
import com.github.meerccie.library_api.borrow.mapper.BorrowMapper;
import com.github.meerccie.library_api.borrow.repository.BorrowRepository;
import com.github.meerccie.library_api.borrow.service.BorrowService;
import com.github.meerccie.library_api.borrow.service.lookup.BorrowLookup;
import com.github.meerccie.library_api.common.constant.BorrowStatus;
import com.github.meerccie.library_api.common.constant.ErrorCode;
import com.github.meerccie.library_api.common.exception.ApiException;
import com.github.meerccie.library_api.member.entity.MemberEntity;
import com.github.meerccie.library_api.member.service.lookup.MemberLookup;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;
    private final BorrowLookup borrowLookup;
    private final MemberLookup memberLookup;
    private final BookCopyLookup bookCopyLookup;
    private final BorrowMapper borrowMapper;

    @Override
    @Transactional
    public BorrowResponse borrowBook(BorrowRequest request) {

        MemberEntity member = memberLookup.findByMembershipNumber(
                request.membershipNumber());

        BookCopyEntity bookCopy = bookCopyLookup.findByAccessionNumber(
                request.accessionNumber());

        if (bookCopy.isDamaged()) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    ErrorCode.INVALID_REQUEST,
                    "Book copy is damaged.");
        }

        if (!bookCopy.isAvailable()) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    ErrorCode.INVALID_REQUEST,
                    "Book copy is already borrowed.");
        }

        BorrowEntity borrow = borrowMapper.toEntity(member, bookCopy);

        bookCopy.setAvailable(false);

        BorrowEntity savedBorrow = borrowRepository.save(borrow);

        return borrowMapper.toResponse(savedBorrow);
    }

    @Override
    @Transactional
    public BorrowResponse returnBook(Long borrowId) {

        BorrowEntity borrow = borrowLookup.findBorrowEntityById(borrowId);

        if (borrow.getStatus() == BorrowStatus.RETURNED) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    ErrorCode.INVALID_REQUEST,
                    "Book has already been returned.");
        }

        borrow.setReturnDate(LocalDate.now());
        borrow.setStatus(BorrowStatus.RETURNED);

        BookCopyEntity bookCopy = borrow.getBookCopy();
        bookCopy.setAvailable(true);

        BorrowEntity updatedBorrow = borrowRepository.save(borrow);

        return borrowMapper.toResponse(updatedBorrow);
    }

    @Override
    public BorrowResponse getBorrowById(Long borrowId) {

        BorrowEntity borrow = borrowLookup.findBorrowEntityById(borrowId);

        return borrowMapper.toResponse(borrow);
    }

    @Override
    public List<BorrowResponse> getAllBorrows() {

        return borrowRepository.findAll()
                .stream()
                .map(borrowMapper::toResponse)
                .toList();
    }

    @Override
    public List<BorrowResponse> getBorrowsByMembershipNumber(
            String membershipNumber) {

        return borrowLookup.findBorrowsByMembershipNumber(membershipNumber)
                .stream()
                .map(borrowMapper::toResponse)
                .toList();
    }

    @Override
    public List<BorrowResponse> getActiveBorrows() {

        return borrowLookup.findActiveBorrows()
                .stream()
                .map(borrowMapper::toResponse)
                .toList();
    }
}