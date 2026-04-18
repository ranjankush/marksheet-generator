package com.example.E_Marksheet.service;

import com.example.E_Marksheet.dto.LoginRequest;
import com.example.E_Marksheet.model.Faculty;
import com.example.E_Marksheet.model.Students;
import com.example.E_Marksheet.repository.FacultyRepository;
import com.example.E_Marksheet.repository.StudentRepository;
import com.example.E_Marksheet.response.LoginResponse;
import com.example.E_Marksheet.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private  AuthenticationManager authenticationManager;
    @Autowired
    private  JwtTokenProvider tokenProvider;
    @Autowired
    private StudentRepository studentRepo;
    @Autowired
    private FacultyRepository facultyRepo;

    /**
     * Login using identifier (rollNumber for students, employeeId for faculty) and password.
     * Falls back to email lookup if identifier lookup fails.
     */
    public LoginResponse login(LoginRequest req) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getIdentifier(),
                        req.getPassword()
                )
        );

        String token = tokenProvider.generateToken(auth);
        UserDetails principal = (UserDetails) auth.getPrincipal();
        String username = principal.getUsername();

        // STUDENT (by roll number)
        Students student = studentRepo.findByRollNumber(username).orElse(null);
        if (student != null) {
            return new LoginResponse(
                    token,
                    student.getName(),
                    student.getEmail(),
                    student.getRole() != null ? student.getRole().getName() : "STUDENT",
                    student.getRollNumber()
            );
        }

        // FACULTY / ADMIN (by employeeId)
        Faculty faculty = facultyRepo.findByEmployeeId(username).orElse(null);
        if (faculty != null) {
            return new LoginResponse(
                    token,
                    faculty.getName(),
                    faculty.getEmail(),
                    faculty.getRole() != null ? faculty.getRole().getName() : "FACULTY",
                    faculty.getEmployeeId()
            );
        }

        // FALLBACKS (email login)
        student = studentRepo.findByEmail(username).orElse(null);
        if (student != null) {
            return new LoginResponse(
                    token,
                    student.getName(),
                    student.getEmail(),
                    student.getRole() != null ? student.getRole().getName() : "STUDENT",
                    student.getRollNumber()
            );
        }

        faculty = facultyRepo.findByEmail(username).orElse(null);
        if (faculty != null) {
            return new LoginResponse(
                    token,
                    faculty.getName(),
                    faculty.getEmail(),
                    faculty.getRole() != null ? faculty.getRole().getName() : "FACULTY",
                    faculty.getEmployeeId()
            );
        }

        throw new RuntimeException("Authenticated user not found in database");
    }

}
