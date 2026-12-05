package com.researchconnect.model;

import jakarta.persistence.*;

@Entity
@Table(name = "research_projects")
public class ResearchProject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1500)
    private String description;

    private String requiredSkills;
    private String status;
    private Long ownerId;
    private String ownerName;
    private String ownerInstitution;

    public ResearchProject() {}

    public ResearchProject(Long id, String title, String description, String requiredSkills, String status, Long ownerId, String ownerName, String ownerInstitution) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requiredSkills = requiredSkills;
        this.status = status;
        this.ownerId = ownerId;
        this.ownerName = ownerName;
        this.ownerInstitution = ownerInstitution;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(String requiredSkills) { this.requiredSkills = requiredSkills; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public String getOwnerInstitution() { return ownerInstitution; }
    public void setOwnerInstitution(String ownerInstitution) { this.ownerInstitution = ownerInstitution; }
}
