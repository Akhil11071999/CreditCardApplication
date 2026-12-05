package com.creditcard.dto;

public class CreditScoreValidationResponse {
    private Long customerId;
    private Integer creditScore;
    private String scoreSource;
    private Integer cardsHeld;
    private String status;

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Integer getCreditScore() { return creditScore; }
    public void setCreditScore(Integer creditScore) { this.creditScore = creditScore; }
    public String getScoreSource() { return scoreSource; }
    public void setScoreSource(String scoreSource) { this.scoreSource = scoreSource; }
    public Integer getCardsHeld() { return cardsHeld; }
    public void setCardsHeld(Integer cardsHeld) { this.cardsHeld = cardsHeld; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
