package com.github.meerccie.library_api.member.service.lookup;

import com.github.meerccie.library_api.member.entity.MemberEntity;
import com.github.meerccie.library_api.member.repository.MemberRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MemberLookup {

    private final MemberRepository memberRepository;

    public MemberEntity findMemberEntityById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Member not found with id: " + id));
    }

        public void validateExists(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new EntityNotFoundException("Member not found: " + id);
        }
    }
}