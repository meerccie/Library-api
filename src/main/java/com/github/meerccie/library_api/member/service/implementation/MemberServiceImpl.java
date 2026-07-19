package com.github.meerccie.library_api.member.service.implementation;

import com.github.meerccie.library_api.member.dto.request.MemberRequest;
import com.github.meerccie.library_api.member.dto.response.MemberResponse;
import com.github.meerccie.library_api.member.entity.MemberEntity;
import com.github.meerccie.library_api.member.mapper.MemberMapper;
import com.github.meerccie.library_api.member.repository.MemberRepository;
import com.github.meerccie.library_api.member.service.MemberService;
import com.github.meerccie.library_api.member.service.lookup.MemberLookup;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;
    private final MemberLookup memberLookup;

    @Override
    public MemberResponse createMember(MemberRequest request) {

        MemberEntity member = memberMapper.toEntity(request);

        MemberEntity saved = memberRepository.save(member);

        return memberMapper.toResponse(saved);
    }

    @Override
    public MemberResponse getMemberById(Long id) {

        MemberEntity member = memberLookup.findMemberEntityById(id);

        return memberMapper.toResponse(member);
    }

    @Override
    public List<MemberResponse> getAllMembers() {

        return memberRepository.findAll()
                .stream()
                .map(memberMapper::toResponse)
                .toList();
    }

    @Override
    public MemberResponse updateMember(Long id, MemberRequest request) {

        MemberEntity member = memberLookup.findMemberEntityById(id);

        member.setFirstName(request.firstName());
        member.setLastName(request.lastName());
        member.setEmail(request.email());
        member.setMembershipNumber(request.membershipNumber());

        MemberEntity updated = memberRepository.save(member);

        return memberMapper.toResponse(updated);
    }

    @Override
    public void deleteMember(Long id) {

        memberLookup.validateExists(id);
        memberRepository.deleteById(id);
    }

    @Override
    public MemberResponse getMemberByMembershipNumber(String membershipNumber) {
        MemberEntity member = memberLookup.findByMembershipNumber(membershipNumber);
        return memberMapper.toResponse(member);
    }

}