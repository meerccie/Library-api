package com.github.meerccie.library_api.borrow.service.implementation;

import com.github.meerccie.library_api.book.entity.BookCopyEntity;
import com.github.meerccie.library_api.book.service.lookup.BookCopyLookup;
import com.github.meerccie.library_api.borrow.dto.request.BorrowRequest;
import com.github.meerccie.library_api.borrow.dto.response.BorrowResponse;
import com.github.meerccie.library_api.borrow.entity.BorrowEntity;
import com.github.meerccie.library_api.borrow.mapper.BorrowMapper;
import com.github.meerccie.library_api.borrow.repository.BorrowRepository;
import com.github.meerccie.library_api.borrow.service.BorrowService;
import com.github.meerccie.library_api.common.constant.BorrowStatus;
import com.github.meerccie.library_api.member.entity.MemberEntity;
import com.github.meerccie.library_api.member.service.lookup.MemberLookup;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;
    private final MemberLookup memberLookup;
    private final BookCopyLookup bookCopyLookup;
    private final BorrowMapper borrowMapper; 

   @Override
@Transactional
public BorrowResponse borrowBook(BorrowRequest request) {

    MemberEntity member =
            memberLookup.findMemberEntityById(request.memberId());

    BookCopyEntity bookCopy =
            bookCopyLookup.findByAccessionNumber(request.accessionNumber());

    if (bookCopy.isDamaged()) {
        throw new IllegalStateException("Book copy is damaged.");
    }

    if (borrowRepository.existsByBookCopyAndStatus(bookCopy, BorrowStatus.BORROWED)) {
        throw new IllegalStateException("Book copy is already borrowed.");
    }

    BorrowEntity borrow =
            borrowMapper.toEntity(member, bookCopy);

    BorrowEntity savedBorrow =
            borrowRepository.save(borrow);

    return borrowMapper.toResponse(savedBorrow);
}
}