package com.example.E_Marksheet.service;

import com.example.E_Marksheet.dto.StudentMarksheetDTO;
import com.example.E_Marksheet.model.Marksheet;
import com.example.E_Marksheet.model.MarksheetItem;
import com.example.E_Marksheet.repository.MarksheetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {

    @Autowired
    private MarksheetRepository marksheetRepo;

    public List<StudentMarksheetDTO> getStudentMarks(
            String rollNumber,
            Integer semester) {

        Marksheet marksheet = marksheetRepo
                .findByRollNumberAndSemester(
                        rollNumber.trim(),
                        semester
                )
                .orElseThrow(() ->
                        new RuntimeException("Marksheet not found")
                );

        if (marksheet.getItems() == null || marksheet.getItems().isEmpty()) {
            throw new RuntimeException("Marks not uploaded yet");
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



}
