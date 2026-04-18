package com.example.E_Marksheet.dto;

import lombok.Data;
import java.util.List;

@Data
public class MarksheetRequest {

    private String rollNumber;
    private String studentName;
    private Integer semester;
    private Long courseId;
    // List of marks for each subject
    private List<SubjectMarksDTO> marks;

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public Integer getSemester() {
        return semester;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public List<SubjectMarksDTO> getMarks() {
        return marks;
    }

    public void setMarks(List<SubjectMarksDTO> marks) {
        this.marks = marks;
    }
}

