package com.creditcard.repository;

import com.creditcard.entity.ApplicationDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationDetailsRepository extends JpaRepository<ApplicationDetails, Long> {
}
