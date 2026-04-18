package com.example.E_Marksheet.controller;

import com.example.E_Marksheet.dto.LoginRequest;
import com.example.E_Marksheet.response.LoginResponse;
import com.example.E_Marksheet.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
//@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Login endpoint for students/faculty/admin.
     * Request body should be:
     * {
     *   "identifier": "21CSE034",  // rollNumber or employeeId (preferred)
     *   "password": "21CSE034"
     * }
     *
     * If your frontend currently sends { "email": "...", "password": "..." }
     * update the frontend to send identifier, or change the LoginRequest DTO accordingly.
     */
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        if (request.getIdentifier() == null && request.getEmail() != null) {
            request.setIdentifier(request.getEmail());
        }
        return authService.login(request);
    }
}
