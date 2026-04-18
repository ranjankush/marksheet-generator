package com.example.E_Marksheet.controller;


import com.example.E_Marksheet.dto.StudentMarksheetDTO;
import com.example.E_Marksheet.model.Marksheet;
import com.example.E_Marksheet.repository.MarksheetRepository;
import com.example.E_Marksheet.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
//@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('STUDENT')")
public class StudentController {

    @Autowired
    private MarksheetRepository marksheetRepo;

    @Autowired
    private StudentService studentService;

    @GetMapping("/search")
    public List<StudentMarksheetDTO> search(
            @RequestParam String rollNo,
            @RequestParam Integer semester) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        System.out.println("AUTH = " + auth);
        System.out.println("AUTHORITIES = " + auth.getAuthorities());

        return studentService.getStudentMarks(rollNo, semester);
    }

}