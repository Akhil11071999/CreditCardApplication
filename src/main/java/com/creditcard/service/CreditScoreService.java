package com.creditcard.service;

import com.creditcard.dto.CreditScoreApiResponse;
import com.creditcard.entity.CreditCardApplication;
import com.creditcard.entity.CreditScore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class CreditScoreService {

    private final RestTemplate restTemplate;

    @Value("${credit-score.api.url:http://localhost:8081/api/credit-score/validate}")
    private String creditScoreUrl;

    @Value("${credit-score.api.name:internal-credit-score-service}")
    private String creditScoreSource;

    public CreditScoreService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public CreditScore validate(CreditCardApplication application, String authorizationHeader) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (authorizationHeader != null) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }

        Map<String, Object> request = Map.of(
                "applicantId", application.getApplicant().getExternalUserId(),
                "applicationId", application.getId(),
                "requestedCreditLimit", application.getRequestedCreditLimit()
        );

        CreditScore creditScore = new CreditScore();
        creditScore.setSource(creditScoreSource);

        try {
            CreditScoreApiResponse response = restTemplate.postForObject(
                    creditScoreUrl,
                    new HttpEntity<>(request, headers),
                    CreditScoreApiResponse.class
            );
            creditScore.setSuccessful(response != null);
            if (response != null) {
                creditScore.setScoreValue(response.getCreditScore());
                creditScore.setResponseMessage(response.getMessage());
            } else {
                creditScore.setResponseMessage("Credit score service returned an empty response");
            }
        } catch (RestClientException exception) {
            creditScore.setSuccessful(false);
            creditScore.setResponseMessage(exception.getMessage());
        }

        application.setStatus(creditScore.isSuccessful()
                ? com.creditcard.entity.ApplicationStatus.UNDER_REVIEW
                : com.creditcard.entity.ApplicationStatus.CREDIT_CHECK_PENDING);
        application.setCreditScore(creditScore);
        return creditScore;
    }
}
