package com.creditcard.service;

import com.creditcard.dto.ActivateCardRequest;
import com.creditcard.dto.ActivateCardResponse;
import com.creditcard.dto.CustomerCreateRequest;
import com.creditcard.dto.CustomerCreateResponse;
import com.creditcard.dto.CustomerResponse;
import com.creditcard.entity.ApplicationDetails;
import com.creditcard.entity.CreditCardDetails;
import com.creditcard.entity.CreditScore;
import com.creditcard.entity.Customer;
import com.creditcard.entity.EmploymentDetails;
import com.creditcard.entity.IdentityDocument;
import com.creditcard.entity.UserEvent;
import com.creditcard.repository.ApplicationDetailsRepository;
import com.creditcard.repository.CreditCardDetailsRepository;
import com.creditcard.repository.CreditScoreRepository;
import com.creditcard.repository.CustomerRepository;
import com.creditcard.repository.EmploymentDetailsRepository;
import com.creditcard.repository.IdentityDocumentRepository;
import com.creditcard.repository.UserEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final EmploymentDetailsRepository employmentRepository;
    private final IdentityDocumentRepository identityDocumentRepository;
    private final CreditScoreRepository creditScoreRepository;
    private final ApplicationDetailsRepository applicationRepository;
    private final CreditCardDetailsRepository creditCardRepository;
    private final UserEventRepository userEventRepository;
    private final OutboxService outboxService;
    private final SecureRandom random = new SecureRandom();

    public CustomerService(CustomerRepository customerRepository,
                           EmploymentDetailsRepository employmentRepository,
                           IdentityDocumentRepository identityDocumentRepository,
                           CreditScoreRepository creditScoreRepository,
                           ApplicationDetailsRepository applicationRepository,
                           CreditCardDetailsRepository creditCardRepository,
                           UserEventRepository userEventRepository,
                           OutboxService outboxService) {
        this.customerRepository = customerRepository;
        this.employmentRepository = employmentRepository;
        this.identityDocumentRepository = identityDocumentRepository;
        this.creditScoreRepository = creditScoreRepository;
        this.applicationRepository = applicationRepository;
        this.creditCardRepository = creditCardRepository;
        this.userEventRepository = userEventRepository;
        this.outboxService = outboxService;
    }

    @Transactional
    public CustomerCreateResponse registerCustomer(CustomerCreateRequest request) {
        Customer customer = customerRepository.findByEmail(request.getEmail()).orElseGet(Customer::new);
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setMobileNumber(request.getMobileNumber());
        customer.setEmail(request.getEmail());
        customer.setGender(request.getGender());
        customer.setMaritalStatus(request.getMaritalStatus());
        customer.setUpdatedAt(LocalDateTime.now());
        customer = customerRepository.save(customer);

        EmploymentDetails employment = new EmploymentDetails();
        employment.setCustomer(customer);
        employment.setEmploymentType(request.getEmploymentType());
        employment.setEmployerName(request.getEmployerName());
        employment.setDesignation(request.getDesignation());
        employment.setAnnualSalary(request.getAnnualSalary());
        employment.setYearsOfExperience(request.getYearsOfExperience());
        employmentRepository.save(employment);

        if (request.getDocumentType() != null) {
            IdentityDocument document = new IdentityDocument();
            document.setCustomer(customer);
            document.setDocumentType(request.getDocumentType());
            document.setDocumentName(request.getDocumentName());
            document.setDocumentNumber(request.getDocumentNumber());
            identityDocumentRepository.save(document);
        }

        CreditScore creditScore = creditScoreRepository.findByCustomerId(customer.getId()).orElseGet(CreditScore::new);
        creditScore.setCustomer(customer);
        creditScore.setCardsHeld(request.getCardsHeld() == null ? 0 : request.getCardsHeld());
        if (creditScore.getCreditScore() == null && request.getCreditScore() != null) {
            creditScore.setCreditScore(request.getCreditScore());
        }
        if (creditScore.getCreditScore() == null) {
            creditScore.setCreditScore(calculateCreditScore(request.getAnnualSalary(), creditScore.getCardsHeld()));
        }
        creditScore.setScoreSource("APPLICATION-RULES");
        creditScoreRepository.save(creditScore);

        ApplicationDetails application = new ApplicationDetails();
        application.setFirstName(request.getFirstName());
        application.setLastName(request.getLastName());
        application.setMobileNumber(request.getMobileNumber());
        application.setEmail(request.getEmail());
        application.setApplicationStatus("SUCCESS");
        application.setEmploymentType(request.getEmploymentType());
        application.setEmployerName(request.getEmployerName());
        application.setDesignation(request.getDesignation());
        application.setAnnualSalary(request.getAnnualSalary());
        application.setYearsOfExperience(request.getYearsOfExperience());
        application.setDocumentType(request.getDocumentType());
        application.setDocumentName(request.getDocumentName());
        application.setDocumentNumber(request.getDocumentNumber());
        application = applicationRepository.save(application);

        UserEvent event = new UserEvent();
        event.setCustomerId(customer.getId());
        event.setApplicationId(application.getApplicationId());
        event.setUserName(customer.getFirstName() + customer.getLastName());
        event.setApplicationStatus(application.getApplicationStatus());
        userEventRepository.save(event);
        outboxService.enqueue("CUSTOMER_REGISTERED", customer.getId().toString(), customer.getId(),
                application.getApplicationId(), application.getApplicationStatus());

        CustomerCreateResponse response = new CustomerCreateResponse();
        response.setCustomerId(customer.getId());
        response.setCreditScore(creditScore.getCreditScore());
        response.setStatus("SUCCESS");
        response.setMessage("Customer created and credit score calculated");
        return response;
    }

    public CustomerResponse getCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + id));
        Integer score = creditScoreRepository.findByCustomerId(id)
                .map(CreditScore::getCreditScore)
                .orElse(null);

        CustomerResponse response = new CustomerResponse();
        response.setCustomerId(customer.getId());
        response.setFirstName(customer.getFirstName());
        response.setLastName(customer.getLastName());
        response.setCreditScore(score);
        return response;
    }

    @Transactional
    public ActivateCardResponse activateCard(ActivateCardRequest request) {
        ApplicationDetails application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Application not found: " + request.getApplicationId()));

        Customer customer = customerRepository.findByEmail(application.getEmail())
                .orElseThrow(() -> new RuntimeException("Customer not found for application"));

        Integer score = creditScoreRepository.findByCustomerId(customer.getId())
                .map(CreditScore::getCreditScore)
                .orElse(request.getCreditScore());

        CreditCardDetails card = new CreditCardDetails();
        card.setApplicationId(application.getApplicationId());
        card.setCustomer(customer);
        card.setUsername(request.getUsername());
        card.setCardNumber(generateCardNumber());
        card.setCvv(random.nextInt(900) + 100);
        card.setCreditPin(random.nextInt(9000) + 1000);
        card.setCardExpiry(LocalDateTime.now().plusYears(5));

        if (score != null && score >= 500) {
            card.setCardType("PLATINUM");
            card.setCardLimit(500000L);
        } else if (score != null && score >= 150) {
            card.setCardType("GOLD");
            card.setCardLimit(200000L);
        } else {
            card.setCardType("CLASSIC");
            card.setCardLimit(50000L);
        }
        card.setStatus(true);
        creditCardRepository.save(card);

        application.setApplicationStatus("APPROVED");
        application.setDmLastUp(LocalDateTime.now());
        applicationRepository.save(application);
        outboxService.enqueue("APPLICATION_STATUS_CHANGED", customer.getId().toString(), customer.getId(),
                application.getApplicationId(), application.getApplicationStatus());

        ActivateCardResponse response = new ActivateCardResponse();
        response.setCardNumber(card.getCardNumber());
        response.setCardType(card.getCardType());
        response.setCardLimit(card.getCardLimit());
        response.setCvv(card.getCvv());
        response.setCardExpiry(card.getCardExpiry());
        response.setStatus(card.getStatus());
        return response;
    }

    int calculateCreditScore(BigDecimal annualSalary, int cardsHeld) {
        if (cardsHeld >= 2) {
            return 300;
        }
        if (annualSalary.compareTo(new BigDecimal("200000")) > 0) {
            return 500;
        }
        if (annualSalary.compareTo(new BigDecimal("50000")) >= 0
                && annualSalary.compareTo(new BigDecimal("200000")) <= 0) {
            return 150;
        }
        return 50;
    }

    private Long generateCardNumber() {
        long number;
        do {
            number = 4000000000000000L + (long) random.nextInt(999999999);
        } while (creditCardRepository.findByCardNumber(number).isPresent());
        return number;
    }
}
