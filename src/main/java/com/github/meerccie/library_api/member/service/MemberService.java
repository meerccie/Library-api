package com.github.meerccie.library_api.member.service;

import com.github.meerccie.library_api.member.dto.request.MemberRequest;
import com.github.meerccie.library_api.member.dto.response.MemberResponse;

import java.util.List;

public interface MemberService {

    MemberResponse createMember(MemberRequest request);

    MemberResponse getMemberById(Long id);

    List<MemberResponse> getAllMembers();

    MemberResponse updateMember(Long id, MemberRequest request);

    void deleteMember(Long id);

    MemberResponse getMemberByMembershipNumber(String membershipNumber);
}