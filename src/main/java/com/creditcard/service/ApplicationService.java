package com.creditcard.service;

import com.creditcard.dto.ApplicationCreateRequest;
import com.creditcard.entity.Applicant;
import com.creditcard.entity.ApplicantDocument;
import com.creditcard.entity.ApplicationStatus;
import com.creditcard.entity.CreditCardApplication;
import com.creditcard.entity.Employment;
import com.creditcard.entity.PersonalDetails;
import com.creditcard.repository.ApplicantRepository;
import com.creditcard.repository.CreditCardApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ApplicationService {

    private final ApplicantRepository applicantRepository;
    private final CreditCardApplicationRepository applicationRepository;
    private final CreditScoreService creditScoreService;
    private final OutboxService outboxService;

    public ApplicationService(ApplicantRepository applicantRepository,
                              CreditCardApplicationRepository applicationRepository,
                              CreditScoreService creditScoreService,
                              OutboxService outboxService) {
        this.applicantRepository = applicantRepository;
        this.applicationRepository = applicationRepository;
        this.creditScoreService = creditScoreService;
        this.outboxService = outboxService;
    }

    @Transactional
    public CreditCardApplication createApplication(ApplicationCreateRequest request, String authorizationHeader) {
        Applicant applicant = applicantRepository.findByExternalUserId(request.getExternalUserId())
                .orElseGet(Applicant::new);

        applicant.setExternalUserId(request.getExternalUserId());
        applicant.setEmail(request.getEmail());

        PersonalDetails personalDetails = applicant.getPersonalDetails() == null
                ? new PersonalDetails() : applicant.getPersonalDetails();
        ApplicationCreateRequest.PersonalDetailsRequest personalRequest = request.getPersonalDetails();
        personalDetails.setFirstName(personalRequest.getFirstName());
        personalDetails.setLastName(personalRequest.getLastName());
        personalDetails.setDateOfBirth(personalRequest.getDateOfBirth());
        personalDetails.setPhoneNumber(personalRequest.getPhoneNumber());
        personalDetails.setAddress(personalRequest.getAddress());
        personalDetails.setCity(personalRequest.getCity());
        personalDetails.setState(personalRequest.getState());
        personalDetails.setPostalCode(personalRequest.getPostalCode());
        personalDetails.setCountry(personalRequest.getCountry());
        applicant.setPersonalDetails(personalDetails);

        Employment employment = applicant.getEmployment() == null
                ? new Employment() : applicant.getEmployment();
        ApplicationCreateRequest.EmploymentRequest employmentRequest = request.getEmployment();
        employment.setEmploymentStatus(employmentRequest.getEmploymentStatus());
        employment.setEmployerName(employmentRequest.getEmployerName());
        employment.setJobTitle(employmentRequest.getJobTitle());
        employment.setAnnualIncome(employmentRequest.getAnnualIncome());
        employment.setYearsEmployed(employmentRequest.getYearsEmployed());
        applicant.setEmployment(employment);

        for (ApplicationCreateRequest.DocumentRequest documentRequest : request.getDocuments()) {
            ApplicantDocument document = new ApplicantDocument();
            document.setDocumentType(documentRequest.getDocumentType());
            document.setFileName(documentRequest.getFileName());
            document.setFileUrl(documentRequest.getFileUrl());
            applicant.addDocument(document);
        }

        CreditCardApplication application = new CreditCardApplication();
        application.setRequestedCreditLimit(request.getRequestedCreditLimit());
        application.setStatus(ApplicationStatus.PENDING);
        applicant.addApplication(application);

        Applicant savedApplicant = applicantRepository.save(applicant);
        CreditCardApplication savedApplication = savedApplicant.getApplications().get(savedApplicant.getApplications().size() - 1);

        creditScoreService.validate(savedApplication, authorizationHeader);
        savedApplication = applicationRepository.save(savedApplication);
        outboxService.enqueue("APPLICATION_SUBMITTED", savedApplicant.getExternalUserId(),
                null, savedApplication.getId(), savedApplication.getStatus().name());
        return savedApplication;
    }
}
