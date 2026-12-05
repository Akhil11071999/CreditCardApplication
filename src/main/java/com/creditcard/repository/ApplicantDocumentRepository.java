package com.creditcard.repository;

import com.creditcard.entity.ApplicantDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicantDocumentRepository extends JpaRepository<ApplicantDocument, Long> {
}
