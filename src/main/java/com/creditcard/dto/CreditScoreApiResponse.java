package com.creditcard.dto;

public class CreditScoreApiResponse {
    private Integer creditScore;
    private String message;

    public Integer getCreditScore() { return creditScore; }
    public void setCreditScore(Integer creditScore) { this.creditScore = creditScore; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
