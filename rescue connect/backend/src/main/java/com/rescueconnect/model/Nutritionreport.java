package com.rescueconnect.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "nutrition_reports")
public class NutritionReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String report;

    @Column(columnDefinition = "TEXT")
    private String allergies;

    @Column(columnDefinition = "TEXT")
    private String recommendations;

    private Long userId;

    public NutritionReport() {}

    public NutritionReport(Long id, String report, String allergies,
                           String recommendations, Long userId) {
        this.id = id;
        this.report = report;
        this.allergies = allergies;
        this.recommendations = recommendations;
        this.userId = userId;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getReport() { return report; }
    public void setReport(String report) { this.report = report; }

    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }

    public String getRecommendations() { return recommendations; }
    public void setRecommendations(String recommendations) { this.recommendations = recommendations; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}

