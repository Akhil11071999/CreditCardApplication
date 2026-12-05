package com.creditcard.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ActivateCardRequest {

    @NotBlank
    private String username;

    @NotNull
    private Long applicationId;

    private Integer creditScore;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }
    public Integer getCreditScore() { return creditScore; }
    public void setCreditScore(Integer creditScore) { this.creditScore = creditScore; }
}
