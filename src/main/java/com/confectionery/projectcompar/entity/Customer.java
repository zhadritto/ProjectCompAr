package com.confectionery.projectcompar.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String callsign;
    private String email;
    private String clearanceLevel;

    public Customer() {}

    public Customer(String callsign, String email, String clearanceLevel) {
        this.callsign = callsign;
        this.email = email;
        this.clearanceLevel = clearanceLevel;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCallsign() { return callsign; }
    public void setCallsign(String callsign) { this.callsign = callsign; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getClearanceLevel() { return clearanceLevel; }
    public void setClearanceLevel(String clearanceLevel) { this.clearanceLevel = clearanceLevel; }
}