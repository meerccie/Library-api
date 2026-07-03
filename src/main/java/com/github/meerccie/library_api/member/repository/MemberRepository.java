package com.github.meerccie.library_api.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.meerccie.library_api.member.entity.MemberEntity;

public interface MemberRepository extends JpaRepository<MemberEntity, Long>{
    
}
