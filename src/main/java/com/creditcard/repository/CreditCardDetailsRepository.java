package com.creditcard.repository;

import com.creditcard.entity.CreditCardDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CreditCardDetailsRepository extends JpaRepository<CreditCardDetails, Long> {
    Optional<CreditCardDetails> findByCardNumber(Long cardNumber);
}
