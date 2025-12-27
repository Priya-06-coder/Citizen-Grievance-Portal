package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Citizen {
    @Id
    private Long citizenId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    @ManyToOne
    private Role role;
    public Citizen(){

    }
    public Citizen(Long citizenId, String firstName, String lastName, String email, String phone, Role role) {
        this.citizenId = citizenId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.role = role;
    }
    public Long getCitizenId() {
        return citizenId;
    }
    public void setCitizenId(Long citizenId) {
        this.citizenId = citizenId;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public Role getRole() {
        return role;
    }
    public void setRole(Role role) {
        this.role = role;
    }

    
}
