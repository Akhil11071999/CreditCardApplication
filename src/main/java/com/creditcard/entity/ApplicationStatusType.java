package com.creditcard.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "application_status_types")
public class ApplicationStatusType {

    @Id
    @Enumerated(EnumType.STRING)
    @Column(name = "status_code", length = 30)
    private ApplicationStatus status;

    @Column(name = "display_name", nullable = false)
    private String displayName;

    @Column(nullable = false)
    private boolean active = true;

    protected ApplicationStatusType() {}

    public ApplicationStatusType(ApplicationStatus status, String displayName) {
        this.status = status;
        this.displayName = displayName;
    }

    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
