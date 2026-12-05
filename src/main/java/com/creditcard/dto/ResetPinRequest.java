package com.creditcard.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ResetPinRequest {

    @NotNull
    private Long applicationId;

    @NotNull
    @Min(1000)
    @Max(9999)
    private Integer newPin;

    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }
    public Integer getNewPin() { return newPin; }
    public void setNewPin(Integer newPin) { this.newPin = newPin; }
}
