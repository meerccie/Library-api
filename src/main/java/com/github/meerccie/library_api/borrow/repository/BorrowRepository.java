package com.github.meerccie.library_api.borrow.repository;

import com.github.meerccie.library_api.book.entity.BookCopyEntity;
import com.github.meerccie.library_api.borrow.entity.BorrowEntity;
import com.github.meerccie.library_api.common.constant.BorrowStatus;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository extends JpaRepository<BorrowEntity, Long>{
    boolean existsByBookCopyAndStatus(BookCopyEntity bookCopy, BorrowStatus status);

    List<BorrowEntity> findByMemberMembershipNumber(String membershipNumber);

    List<BorrowEntity> findByStatus(BorrowStatus status);
}
