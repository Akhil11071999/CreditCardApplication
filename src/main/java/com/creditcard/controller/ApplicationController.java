package com.creditcard.controller;

import com.creditcard.dto.ApplicationCreateRequest;
import com.creditcard.entity.CreditCardApplication;
import com.creditcard.repository.CreditCardApplicationRepository;
import com.creditcard.service.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;
    private final CreditCardApplicationRepository applicationRepository;

    public ApplicationController(ApplicationService applicationService,
                                  CreditCardApplicationRepository applicationRepository) {
        this.applicationService = applicationService;
        this.applicationRepository = applicationRepository;
    }

    @PostMapping
    public ResponseEntity<CreditCardApplication> create(
            @Valid @RequestBody ApplicationCreateRequest request,
            @RequestHeader(value = "Authorization", required = false) String authorizationHeader) {
        CreditCardApplication application = applicationService.createApplication(request, authorizationHeader);
        return ResponseEntity.created(URI.create("/api/applications/" + application.getId())).body(application);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreditCardApplication> getById(@PathVariable Long id) {
        return applicationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
