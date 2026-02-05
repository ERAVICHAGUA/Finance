package com.engineai.finance.user.dto;

public class UserResponse {

    private Long id;
    private String email;
    private String status;
    private String createdAt;

    public UserResponse(Long id, String email, String status, String createdAt) {
        this.id = id;
        this.email = email;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getStatus() { return status; }
    public String getCreatedAt() { return createdAt; }
}