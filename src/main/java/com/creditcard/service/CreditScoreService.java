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

@Service
public class CreditScoreService {

    private final RestTemplate restTemplate;

    @Value("${credit-score.api.url:http://localhost:8081/api/credit-score/validate}")
    private String creditScoreUrl;

    public CreditScoreService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public CreditScore validate(CreditCardApplication application, String authorizationHeader) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (authorizationHeader != null) {
            headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader);
        }

        CreditScore creditScore = new CreditScore();
        creditScore.setScoreSource("external-credit-score-service");

        try {
            CreditScoreApiResponse response = restTemplate.postForObject(
                    creditScoreUrl,
                    new HttpEntity<>(application.getId(), headers),
                    CreditScoreApiResponse.class
            );
            if (response != null) {
                creditScore.setCreditScore(response.getCreditScore());
            }
        } catch (RestClientException exception) {
            creditScore.setCreditScore(null);
        }

        return creditScore;
    }
}
