package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Grievance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long grievanceId;
    private String title;
    private String description;
    private String priority;
    @ManyToOne
    private Citizen complaint;
    @ManyToOne
    private GrievanceCategory grievanceCategory;
    public Grievance(){

    }
    
    public Grievance(Long grievanceId, String title, String description, String priority, Citizen complaint,
            GrievanceCategory grievanceCategory) {
        this.grievanceId = grievanceId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.complaint = complaint;
        this.grievanceCategory = grievanceCategory;
    }

    public Long getGrievanceId() {
        return grievanceId;
    }
    public void setGrievanceId(Long grievanceId) {
        this.grievanceId = grievanceId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }

    public Citizen getComplaint() {
        return complaint;
    }

    public void setComplaint(Citizen complaint) {
        this.complaint = complaint;
    }

    public GrievanceCategory getGrievanceCategory() {
        return grievanceCategory;
    }

    public void setGrievanceCategory(GrievanceCategory grievanceCategory) {
        this.grievanceCategory = grievanceCategory;
    }
    
    

}
