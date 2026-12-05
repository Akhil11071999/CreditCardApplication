package com.creditcard.repository;

import com.creditcard.entity.CreditCardApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditCardApplicationRepository extends JpaRepository<CreditCardApplication, Long> {
}
