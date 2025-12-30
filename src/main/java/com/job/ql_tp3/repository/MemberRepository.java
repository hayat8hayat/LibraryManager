package com.job.ql_tp3.repository;

import com.job.ql_tp3.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;


public interface MemberRepository extends JpaRepository<Member, Long> {
    // Ajoutez des méthodes personnalisées si nécessaire
}
