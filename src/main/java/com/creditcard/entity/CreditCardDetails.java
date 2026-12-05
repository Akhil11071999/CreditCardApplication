package com.creditcard.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "credit_card_details")
public class CreditCardDetails {

    @Id
    @Column(name = "application_id")
    private Long applicationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "username")
    private String username;

    @Column(name = "card_number", unique = true)
    private Long cardNumber;

    private Integer cvv;

    @Column(name = "credit_pin")
    private Integer creditPin;

    @Column(name = "card_expiry")
    private LocalDateTime cardExpiry;

    @Column(name = "card_type")
    private String cardType;

    @Column(name = "card_network", nullable = false)
    private String cardNetwork = "VISA";

    private Boolean status = false;

    @Column(name = "card_limit")
    private Long cardLimit;

    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Long getCardNumber() { return cardNumber; }
    public void setCardNumber(Long cardNumber) { this.cardNumber = cardNumber; }
    public Integer getCvv() { return cvv; }
    public void setCvv(Integer cvv) { this.cvv = cvv; }
    public Integer getCreditPin() { return creditPin; }
    public void setCreditPin(Integer creditPin) { this.creditPin = creditPin; }
    public LocalDateTime getCardExpiry() { return cardExpiry; }
    public void setCardExpiry(LocalDateTime cardExpiry) { this.cardExpiry = cardExpiry; }
    public String getCardType() { return cardType; }
    public void setCardType(String cardType) { this.cardType = cardType; }
    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }
    public Long getCardLimit() { return cardLimit; }
    public void setCardLimit(Long cardLimit) { this.cardLimit = cardLimit; }
    public String getCardNetwork() { return cardNetwork; }
    public void setCardNetwork(String cardNetwork) { this.cardNetwork = cardNetwork; }
}
