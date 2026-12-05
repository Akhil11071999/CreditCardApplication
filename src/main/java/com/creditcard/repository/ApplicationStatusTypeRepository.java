package com.creditcard.repository;

import com.creditcard.entity.ApplicationStatus;
import com.creditcard.entity.ApplicationStatusType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationStatusTypeRepository extends JpaRepository<ApplicationStatusType, ApplicationStatus> {
}
