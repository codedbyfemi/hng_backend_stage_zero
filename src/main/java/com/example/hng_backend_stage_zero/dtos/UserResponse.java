package com.example.hng_backend_stage_zero.dtos;

import java.util.Map;

// Response classes
public class UserResponse {
    private String status;
    private User user;
    private String timestamp;
    private String fact;

    // Constructor
    public UserResponse(String status, User user, String timestamp, String fact) {
        this.status = status;
        this.user = user;
        this.timestamp = timestamp;
        this.fact = fact;
    }

    // Getters and setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getFact() { return fact; }
    public void setFact(String fact) { this.fact = fact; }
}
