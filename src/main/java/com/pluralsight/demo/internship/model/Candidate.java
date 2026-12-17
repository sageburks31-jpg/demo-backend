package com.pluralsight.demo.internship.model;

import jakarta.persistence.*;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "ID")
    private Long id;

    @Column(columnDefinition = "NAME")
    private String name;

    @Column(columnDefinition = "EMAIL")
    private String email;

    @Column(columnDefinition = "FIELD_OF_STUDY")
    private String fieldOfStudy;

    @Column(columnDefinition = "PUBLISHED")
    private Boolean published;

    // Constructors
    public Candidate() {
    }

    public Candidate(String name, String email, String fieldOfStudy) {
        this.name = name;
        this.email = email;
        this.fieldOfStudy = fieldOfStudy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public Boolean isPublished() {
        return published;
    }

    public void setPublished(Boolean published) {
        this.published = published;
    }

}
