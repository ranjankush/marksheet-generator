package com.example.E_Marksheet.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "marksheet",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"roll_number", "semester"})
        }
)
public class Marksheet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "roll_number")
    private String rollNumber;
    @Column(name = "student_name")
    private String studentName;
    private Integer semester;

    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private Faculty createdBy;

    @OneToMany(
            mappedBy = "marksheet",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<MarksheetItem> items = new ArrayList<>();

    // getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public Faculty getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Faculty createdBy) {
        this.createdBy = createdBy;
    }

    public List<MarksheetItem> getItems() {
        return items;
    }

    public void setItems(List<MarksheetItem> items) {
        this.items = items;
    }
}
//@Entity
//@Table(name = "marksheets")
//@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
//@Data
//public class Marksheet {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String rollNumber;
//    private String studentName;
//    private Integer semester;
//
//    @ManyToOne
//    @JoinColumn(name = "subject_id")
//    private Subject subject;
//
//    private int internalMarks;
//    private int externalMarks;
//    private int totalMarks;
//    private String grade;
//
//    @ManyToOne
//    @JoinColumn(name = "faculty_id")
//    private Faculty createdBy;
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getRollNumber() {
//        return rollNumber;
//    }
//
//    public void setRollNumber(String rollNumber) {
//        this.rollNumber = rollNumber;
//    }
//
//    public String getStudentName() {
//        return studentName;
//    }
//
//    public void setStudentName(String studentName) {
//        this.studentName = studentName;
//    }
//
//    public Integer getSemester() {
//        return semester;
//    }
//
//    public void setSemester(Integer semester) {
//        this.semester = semester;
//    }
//
//    public Subject getSubject() {
//        return subject;
//    }
//
//    public void setSubject(Subject subject) {
//        this.subject = subject;
//    }
//
//    public int getInternalMarks() {
//        return internalMarks;
//    }
//
//    public void setInternalMarks(int internalMarks) {
//        this.internalMarks = internalMarks;
//    }
//
//    public int getExternalMarks() {
//        return externalMarks;
//    }
//
//    public void setExternalMarks(int externalMarks) {
//        this.externalMarks = externalMarks;
//    }
//
//    public int getTotalMarks() {
//        return totalMarks;
//    }
//
//    public void setTotalMarks(int totalMarks) {
//        this.totalMarks = totalMarks;
//    }
//
//    public String getGrade() {
//        return grade;
//    }
//
//    public void setGrade(String grade) {
//        this.grade = grade;
//    }
//
//    public Faculty getCreatedBy() {
//        return createdBy;
//    }
//
//    public void setCreatedBy(Faculty createdBy) {
//        this.createdBy = createdBy;
//    }
//}
