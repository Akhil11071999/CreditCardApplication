package com.creditcard.repository;

import com.creditcard.entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApplicantRepository extends JpaRepository<Applicant, Long> {
    Optional<Applicant> findByExternalUserId(String externalUserId);
    Optional<Applicant> findByEmail(String email);
}
