package com.github.meerccie.library_api.member.dto.response;

public record MemberResponse(
    
    Long id,
    String fullName,
    String email,
    String membershipNumber
) {}