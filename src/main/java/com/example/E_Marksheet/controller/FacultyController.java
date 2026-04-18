package com.example.E_Marksheet.controller;

import com.example.E_Marksheet.dto.MarksheetRequest;
import com.example.E_Marksheet.dto.StudentMarksheetDTO;
import com.example.E_Marksheet.model.Students;
import com.example.E_Marksheet.model.Subject;
import com.example.E_Marksheet.repository.SubjectRepository;
import com.example.E_Marksheet.service.AdminService;
import com.example.E_Marksheet.service.FacultyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
//@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('FACULTY')")
public class FacultyController {

    @Autowired
    private FacultyService facultyService;
    @Autowired
    private AdminService adminService;
    @Autowired
    private SubjectRepository subjectRepo;

    //  Create ONE marksheet with MANY subjects
    @PostMapping("/create-marksheet")
    public String createMarksheet(
            @Valid @RequestBody MarksheetRequest req,
            Authentication auth) {

        facultyService.createMarksheet(auth.getName(), req);
        return "Marksheet submitted successfully";
    }

    //  Faculty can view student marksheet (READ ONLY)
    @GetMapping("/view-marksheet")
    public List<StudentMarksheetDTO> viewMarks(
            @RequestParam String name,
            @RequestParam String rollNo,
            @RequestParam Integer semester) {

        return facultyService.viewMarks(rollNo, name, semester);
    }

    //  Load subjects by semester (helper for UI)
    @GetMapping("/get-subjects")
    public List<Subject> getSubjectsBySemester(
            @RequestParam Integer semester) {

        return subjectRepo.findBySemester(semester);
    }

    @GetMapping("/subjects")
    public List<Subject> getSubjects(
            @RequestParam Long courseId,
            @RequestParam int semester
    ) {
        return adminService.getSubjectsByCourseAndSemester(courseId, semester);
    }
    @GetMapping("/students")
    public List<Students> getAllUsers() {
        return facultyService.getAllUsers();
    }


    @GetMapping("/marksheet-exists")
    public boolean marksheetExists(
            @RequestParam String rollNo,
            @RequestParam Integer semester) {

        return facultyService.marksheetExists(rollNo, semester);
    }

}
