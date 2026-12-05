package com.creditcard.dto;

import java.time.LocalDateTime;

public class ActivateCardResponse {
    private Long cardNumber;
    private String cardType;
    private Long cardLimit;
    private Integer cvv;
    private LocalDateTime cardExpiry;
    private Boolean status;
    private String cardNetwork;

    public Long getCardNumber() { return cardNumber; }
    public void setCardNumber(Long cardNumber) { this.cardNumber = cardNumber; }
    public String getCardType() { return cardType; }
    public void setCardType(String cardType) { this.cardType = cardType; }
    public Long getCardLimit() { return cardLimit; }
    public void setCardLimit(Long cardLimit) { this.cardLimit = cardLimit; }
    public Integer getCvv() { return cvv; }
    public void setCvv(Integer cvv) { this.cvv = cvv; }
    public LocalDateTime getCardExpiry() { return cardExpiry; }
    public void setCardExpiry(LocalDateTime cardExpiry) { this.cardExpiry = cardExpiry; }
    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }
    public String getCardNetwork() { return cardNetwork; }
    public void setCardNetwork(String cardNetwork) { this.cardNetwork = cardNetwork; }
}
