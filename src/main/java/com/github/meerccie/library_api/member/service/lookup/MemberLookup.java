package com.github.meerccie.library_api.member.service.lookup;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.github.meerccie.library_api.common.constant.ErrorCode;
import com.github.meerccie.library_api.common.exception.ApiException;
import com.github.meerccie.library_api.member.entity.MemberEntity;
import com.github.meerccie.library_api.member.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MemberLookup {

    private final MemberRepository memberRepository;

    public MemberEntity findMemberEntityById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Member not found with id: " + id));
    }

    public MemberEntity findByMembershipNumber(String membershipNumber) {
        return memberRepository.getMemberByMembershipNumber(membershipNumber)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Member not found with membership number: " + membershipNumber));
    }

    public void validateExists(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new ApiException(
                    HttpStatus.NOT_FOUND,
                    ErrorCode.RESOURCE_NOT_FOUND,
                    "Member not found with id: " + id);
        }
    }
}