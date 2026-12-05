package com.creditcard.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "applicants")
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "external_user_id", nullable = false, unique = true)
    private String externalUserId;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToOne(mappedBy = "applicant", cascade = CascadeType.ALL, orphanRemoval = true)
    private PersonalDetails personalDetails;

    @OneToOne(mappedBy = "applicant", cascade = CascadeType.ALL, orphanRemoval = true)
    private Employment employment;

    @OneToMany(mappedBy = "applicant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApplicantDocument> documents = new ArrayList<>();

    @OneToMany(mappedBy = "applicant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CreditCardApplication> applications = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getExternalUserId() { return externalUserId; }
    public void setExternalUserId(String externalUserId) { this.externalUserId = externalUserId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public PersonalDetails getPersonalDetails() { return personalDetails; }
    public void setPersonalDetails(PersonalDetails personalDetails) {
        this.personalDetails = personalDetails;
        if (personalDetails != null) personalDetails.setApplicant(this);
    }

    public Employment getEmployment() { return employment; }
    public void setEmployment(Employment employment) {
        this.employment = employment;
        if (employment != null) employment.setApplicant(this);
    }

    public List<ApplicantDocument> getDocuments() { return documents; }
    public void setDocuments(List<ApplicantDocument> documents) { this.documents = documents; }
    public void addDocument(ApplicantDocument document) {
        documents.add(document);
        document.setApplicant(this);
    }

    public List<CreditCardApplication> getApplications() { return applications; }
    public void setApplications(List<CreditCardApplication> applications) { this.applications = applications; }
    public void addApplication(CreditCardApplication application) {
        applications.add(application);
        application.setApplicant(this);
    }
}
