package com.example.E_Marksheet.dto;

public class MarksheetListDTO {

    private Long marksheetId;
    private String rollNumber;
    private String studentName;
    private Integer semester;

    public MarksheetListDTO(Long marksheetId, String rollNumber, String studentName, Integer semester) {
        this.marksheetId = marksheetId;
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.semester = semester;
    }

    public Long getMarksheetId() {
        return marksheetId;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public Integer getSemester() {
        return semester;
    }
}
