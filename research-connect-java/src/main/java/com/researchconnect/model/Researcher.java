package com.researchconnect.model;

import jakarta.persistence.*;

@Entity
@Table(name = "researchers")
public class Researcher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String institution;
    private String roleTitle;

    @Column(length = 1000)
    private String bio;

    @Column(length = 500)
    private String skills;

    @Column(length = 500)
    private String researchInterests;

    public Researcher() {}

    public Researcher(Long id, String name, String email, String password, String institution, String roleTitle, String bio, String skills, String researchInterests) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.institution = institution;
        this.roleTitle = roleTitle;
        this.bio = bio;
        this.skills = skills;
        this.researchInterests = researchInterests;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getInstitution() { return institution; }
    public void setInstitution(String institution) { this.institution = institution; }
    public String getRoleTitle() { return roleTitle; }
    public void setRoleTitle(String roleTitle) { this.roleTitle = roleTitle; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
    public String getResearchInterests() { return researchInterests; }
    public void setResearchInterests(String researchInterests) { this.researchInterests = researchInterests; }
}
