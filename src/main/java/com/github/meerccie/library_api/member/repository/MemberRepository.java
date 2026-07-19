package com.github.meerccie.library_api.member.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.github.meerccie.library_api.member.entity.MemberEntity;

public interface MemberRepository extends JpaRepository<MemberEntity, Long>{

    Optional<MemberEntity> getMemberByMembershipNumber(String membershipNumber);
    
}
