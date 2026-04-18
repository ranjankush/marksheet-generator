package com.example.E_Marksheet.controller;

import com.example.E_Marksheet.dto.*;
import com.example.E_Marksheet.model.*;
import com.example.E_Marksheet.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
//@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    @Autowired
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ---------- Student Management ----------
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add-student")
    public ResponseEntity<Students> createUser(@RequestBody CreateUserRequest req) {
        Students s = adminService.createUser(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(s);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/upload-students")
    public ResponseEntity<String> uploadStudents(
            @RequestParam("file") MultipartFile file) {

        adminService.uploadStudentsFromExcel(file);
        return ResponseEntity.ok("Students uploaded successfully");
    }

    @GetMapping("/admin/get-student")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Students> getAllUsers() {
        return adminService.getAllUsers();
    }


    @GetMapping("/admin/get-student/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Students getUserById(@PathVariable Long id) {
        return adminService.getUserById(id);
    }

    @DeleteMapping("/admin/student/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUsers(@PathVariable Long id) {
        adminService.deleteUser(id);
    }

    // ---------- Faculty Management ----------
    @GetMapping("/admin/faculty")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Faculty> listFaculty() {
        return adminService.listFaculty();
    }

    @PostMapping("/admin/add-faculty")
    @PreAuthorize("hasRole('ADMIN')")
    public Faculty createFaculty(@RequestBody Faculty faculty) {
        return adminService.createFaculty(faculty);
    }

    @PutMapping("/admin/faculty/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Faculty updateFaculty(@PathVariable Long id, @RequestBody Faculty updated) {
        return adminService.updateFaculty(id, updated);
    }

    @PostMapping("/admin/faculty/{id}/reset-password")
    @PreAuthorize("hasRole('ADMIN')")
    public void resetFacultyPassword(
            @PathVariable Long id,
            @RequestParam String newPassword) {

        adminService.resetFacultyPassword(id, newPassword);
    }

    @DeleteMapping("/admin/faculty/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteFaculty(@PathVariable Long id) {
        adminService.deleteFaculty(id);
    }

    // ---------- Course Management ----------
    @GetMapping("/courses")
    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    public List<Course> getCourses() {
        return adminService.getCourses();
    }

    @PostMapping("/admin/add-courses")
    @PreAuthorize("hasRole('ADMIN')")
    public Course createCourse(@RequestBody Course c) {
        return adminService.createCourse(c);
    }

    @PutMapping("/admin/courses/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course c) {
        return adminService.updateCourse(id, c);
    }

    @DeleteMapping("/admin/courses/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteCourse(@PathVariable Long id) {
        adminService.deleteCourse(id);
    }


    //  ADD SUBJECT
    @PostMapping("/admin/add-subjects")
    @PreAuthorize("hasRole('ADMIN')")
    public Subject addSubject(@RequestBody SubjectDTO dto) {
        return adminService.createSubjectFromDTO(dto);
    }

    //  GET SUBJECTS (COURSE + SEMESTER WISE)
    @GetMapping("/admin/subjects")
//
    @PreAuthorize("hasRole('ADMIN')")
    public List<Subject> getSubjects(
            @RequestParam Long courseId,
            @RequestParam int semester
    ) {
        return adminService.getSubjectsByCourseAndSemester(courseId, semester);
    }

    //  DELETE SUBJECT
    @DeleteMapping("/admin/subjects/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteSubject(@PathVariable Long id) {
        adminService.deleteSubject(id);
    }

    // ---------- Marksheet Management (FIXED) ----------

    //  List marksheets (header only)
    @GetMapping("/admin/marksheets")
    @PreAuthorize("hasRole('ADMIN')")
    public List<MarksheetListDTO> getAllMarksheets() {
        return adminService.getAllMarksheets();
    }

    //  View full marksheet (header + items)
    @GetMapping("/admin/marksheets/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public AdminMarksheetViewDTO getMarksheetById(@PathVariable Long id) {
        return adminService.getMarksheetById(id);
    }

    //  Update SUBJECT marks (NOT marksheet)
    @PutMapping("/admin/marksheets/items/{itemId}")
    @PreAuthorize("hasRole('ADMIN')")
    public MarksheetItem updateMarksheetItem(
            @PathVariable Long itemId,
            @Valid @RequestBody UpdateMarksheetItemDTO dto) {

        return adminService.adminUpdateMarksheetItem(itemId, dto);
    }

    //  Delete marksheet (cascade deletes items)
    @DeleteMapping("/admin/marksheets/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteMarksheet(@PathVariable Long id) {
        adminService.deleteMarksheet(id);
    }
}
