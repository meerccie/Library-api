package com.github.meerccie.library_api.member.mapper;

import com.github.meerccie.library_api.member.dto.request.MemberRequest;
import com.github.meerccie.library_api.member.dto.response.MemberResponse;
import com.github.meerccie.library_api.member.entity.MemberEntity;

import org.springframework.stereotype.Component;

@Component
public class MemberMapper {

    public MemberEntity toEntity(MemberRequest request) {
        return MemberEntity.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .membershipNumber(request.membershipNumber())
                .build();
    }

    public MemberResponse toResponse(MemberEntity member) {
        return new MemberResponse(
                member.getId(),
                member.getFullName(),
                member.getEmail(),
                member.getMembershipNumber()
        );
    }
}