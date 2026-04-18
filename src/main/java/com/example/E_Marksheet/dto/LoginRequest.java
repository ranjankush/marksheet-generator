package com.example.E_Marksheet.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String identifier;  // rollNumber or employeeId
    private String password;
    private String email;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
