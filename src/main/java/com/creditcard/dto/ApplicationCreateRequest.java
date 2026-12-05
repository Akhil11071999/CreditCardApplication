package com.creditcard.dto;

import com.creditcard.entity.ApplicantDocument.DocumentType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ApplicationCreateRequest {

    @NotBlank
    private String externalUserId;

    @Email
    @NotBlank
    private String email;

    @Valid
    @NotNull
    private PersonalDetailsRequest personalDetails;

    @Valid
    @NotNull
    private EmploymentRequest employment;

    @NotNull
    private BigDecimal requestedCreditLimit;

    @Valid
    private List<DocumentRequest> documents = new ArrayList<>();

    public static class PersonalDetailsRequest {
        @NotBlank private String firstName;
        @NotBlank private String lastName;
        @NotNull private LocalDate dateOfBirth;
        @NotBlank private String phoneNumber;
        @NotBlank private String address;
        private String city;
        private String state;
        private String postalCode;
        private String country;

        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        public LocalDate getDateOfBirth() { return dateOfBirth; }
        public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getState() { return state; }
        public void setState(String state) { this.state = state; }
        public String getPostalCode() { return postalCode; }
        public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
    }

    public static class EmploymentRequest {
        @NotBlank private String employmentStatus;
        private String employerName;
        private String jobTitle;
        @NotNull private BigDecimal annualIncome;
        private Integer yearsEmployed;

        public String getEmploymentStatus() { return employmentStatus; }
        public void setEmploymentStatus(String employmentStatus) { this.employmentStatus = employmentStatus; }
        public String getEmployerName() { return employerName; }
        public void setEmployerName(String employerName) { this.employerName = employerName; }
        public String getJobTitle() { return jobTitle; }
        public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
        public BigDecimal getAnnualIncome() { return annualIncome; }
        public void setAnnualIncome(BigDecimal annualIncome) { this.annualIncome = annualIncome; }
        public Integer getYearsEmployed() { return yearsEmployed; }
        public void setYearsEmployed(Integer yearsEmployed) { this.yearsEmployed = yearsEmployed; }
    }

    public static class DocumentRequest {
        @NotNull private DocumentType documentType;
        @NotBlank private String fileName;
        @NotBlank private String fileUrl;

        public DocumentType getDocumentType() { return documentType; }
        public void setDocumentType(DocumentType documentType) { this.documentType = documentType; }
        public String getFileName() { return fileName; }
        public void setFileName(String fileName) { this.fileName = fileName; }
        public String getFileUrl() { return fileUrl; }
        public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
    }

    public String getExternalUserId() { return externalUserId; }
    public void setExternalUserId(String externalUserId) { this.externalUserId = externalUserId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public PersonalDetailsRequest getPersonalDetails() { return personalDetails; }
    public void setPersonalDetails(PersonalDetailsRequest personalDetails) { this.personalDetails = personalDetails; }
    public EmploymentRequest getEmployment() { return employment; }
    public void setEmployment(EmploymentRequest employment) { this.employment = employment; }
    public BigDecimal getRequestedCreditLimit() { return requestedCreditLimit; }
    public void setRequestedCreditLimit(BigDecimal requestedCreditLimit) { this.requestedCreditLimit = requestedCreditLimit; }
    public List<DocumentRequest> getDocuments() { return documents; }
    public void setDocuments(List<DocumentRequest> documents) { this.documents = documents; }
}
