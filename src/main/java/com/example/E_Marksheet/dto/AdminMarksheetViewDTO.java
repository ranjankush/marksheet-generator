package com.example.E_Marksheet.dto;

import lombok.Data;

import java.util.List;

@Data
public class AdminMarksheetViewDTO {
    private Long id;
    private String studentName;
    private String rollNumber;
    private Integer semester;
    private String course;
    private List<SubjectMarksDTO> subjects;

    public AdminMarksheetViewDTO(Long id, String studentName, String rollNumber, Integer semester, String course, List<SubjectMarksDTO> subjects) {
        this.id = id;
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.semester = semester;
        this.course = course;
        this.subjects = subjects;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public List<SubjectMarksDTO> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<SubjectMarksDTO> subjects) {
        this.subjects = subjects;
    }
}
