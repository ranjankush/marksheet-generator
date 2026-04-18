package com.example.E_Marksheet.service;

import com.example.E_Marksheet.dto.StudentMarksheetDTO;
import com.example.E_Marksheet.dto.SubjectMarksDTO;
import com.example.E_Marksheet.model.*;
import com.example.E_Marksheet.repository.FacultyRepository;
import com.example.E_Marksheet.repository.MarksheetRepository;
import com.example.E_Marksheet.repository.StudentRepository;
import com.example.E_Marksheet.repository.SubjectRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.E_Marksheet.dto.MarksheetRequest;
import java.util.List;

@Service
@Transactional
public class FacultyService {

    @Autowired
    private FacultyRepository facultyRepo;
    @Autowired private SubjectRepository subjectRepo;
    @Autowired private MarksheetRepository marksheetRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Transactional
    public void createMarksheet(String principal, MarksheetRequest req) {

        // 1️⃣ Find faculty
        Faculty faculty = facultyRepo.findByEmail(principal)
                .orElseGet(() ->
                        facultyRepo.findByEmployeeId(principal)
                                .orElseThrow(() ->
                                        new RuntimeException("Faculty not found: " + principal)
                                )
                );

        // 2️⃣ Validate subjects
        List<Subject> subjects = subjectRepo.findByCourseIdAndSemester(
                req.getCourseId(),
                req.getSemester()
        );

        if (subjects.isEmpty()) {
            throw new RuntimeException("No subjects found for selected course and semester");
        }

        // 3️⃣ CREATE ONE MARKSHEET (HEADER)
        Marksheet marksheet = new Marksheet();
        marksheet.setRollNumber(req.getRollNumber());
        marksheet.setStudentName(req.getStudentName());
        marksheet.setSemester(req.getSemester());
        marksheet.setCreatedBy(faculty);

        // 4️⃣ CREATE MANY MARKSHEET ITEMS (SUBJECTS)
        for (Subject subject : subjects) {

            SubjectMarksDTO marks = req.getMarks().stream()
                    .filter(m -> m.getSubjectId().equals(subject.getId()))
                    .findFirst()
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Marks missing for subject: " + subject.getSubjectName()
                            )
                    );

            MarksheetItem item = new MarksheetItem();
            item.setMarksheet(marksheet);
            item.setSubject(subject);
            item.setInternalMarks(marks.getInternalMarks());
            item.setExternalMarks(marks.getExternalMarks());

            int total = marks.getInternalMarks() + marks.getExternalMarks();
            item.setTotalMarks(total);
            item.setGrade(calculateGrade(total));

            marksheet.getItems().add(item);
        }

        // 5️⃣ SAVE ONCE (CASCADE SAVES ITEMS)
        marksheetRepo.save(marksheet);
    }



    private String calculateGrade(int total) {
        return total >= 90 ? "A+" :
                total >= 80 ? "A" :
                        total >= 70 ? "B" :
                                total >= 60 ? "C" :
                                        total >= 50 ? "D" : "F";
    }

    public List<StudentMarksheetDTO> viewMarks(
            String rollNumber,
            String name,
            Integer semester) {

        Marksheet marksheet = marksheetRepo
                .findByRollNumberAndSemester(
                        rollNumber.trim(),
                        semester
                )
                .orElseThrow(() ->
                        new RuntimeException("Marksheet not found")
                );

        // Optional name validation
        if (!marksheet.getStudentName().equalsIgnoreCase(name.trim())) {
            throw new RuntimeException("Student name does not match");
        }

        return marksheet.getItems()
                .stream()
                .map(item -> new StudentMarksheetDTO(
                        item.getSubject().getSubjectCode(),
                        item.getSubject().getSubjectName(),
                        item.getInternalMarks(),
                        item.getExternalMarks(),
                        item.getTotalMarks(),
                        item.getGrade()
                ))
                .toList();
    }

    public List<Students> getAllUsers() { return studentRepo.findAll(); }

    public boolean marksheetExists(String rollNo, Integer semester) {
        return marksheetRepo.existsByRollNumberAndSemester(rollNo, semester);
    }


}
