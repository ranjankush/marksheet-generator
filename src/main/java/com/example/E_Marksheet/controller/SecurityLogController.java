package com.example.E_Marksheet.controller;

import com.example.E_Marksheet.model.SecurityLog;
import com.example.E_Marksheet.repository.SecurityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/security")
@CrossOrigin("*")
@PreAuthorize("hasRole('ADMIN')")
public class SecurityLogController {

    @Autowired
    private SecurityLogRepository logRepo;

    @GetMapping("/logs")
    public List<SecurityLog> getLogs() {
        return logRepo.findTop50ByOrderByTimestampDesc();
    }
}