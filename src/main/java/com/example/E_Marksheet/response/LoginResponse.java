package com.example.E_Marksheet.response;


import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private String name;
    private String email;
    private String role;

    // ✅ NEW (rollNumber OR employeeId)
    private String identifier;

    public LoginResponse(
            String token,
            String name,
            String email,
            String role,
            String identifier
    ) {
        this.token = token;
        this.name = name;
        this.email = email;
        this.role = role;
        this.identifier = identifier;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getToken() {
        return token;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}
