package com.creditcard.config;

import com.creditcard.entity.ApplicationStatus;
import com.creditcard.entity.ApplicationStatusType;
import com.creditcard.repository.ApplicationStatusTypeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class ApplicationStatusSeeder {

    @Bean
    public CommandLineRunner seedApplicationStatuses(ApplicationStatusTypeRepository repository) {
        return args -> {
            Map<ApplicationStatus, String> statuses = Map.of(
                    ApplicationStatus.DRAFT, "Draft",
                    ApplicationStatus.PENDING, "Pending",
                    ApplicationStatus.UNDER_REVIEW, "Under Review",
                    ApplicationStatus.CREDIT_CHECK_PENDING, "Credit Check Pending",
                    ApplicationStatus.APPROVED, "Approved",
                    ApplicationStatus.DECLINED, "Declined",
                    ApplicationStatus.CANCELLED, "Cancelled"
            );

            statuses.forEach((status, displayName) ->
                    repository.findById(status).orElseGet(() ->
                            repository.save(new ApplicationStatusType(status, displayName))));
        };
    }
}
