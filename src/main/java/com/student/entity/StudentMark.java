package com.student.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "StudentMarks")
public class StudentMark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "StudentID")
    private Integer studentId;

    @Column(name = "StudentName", nullable = false, length = 100)
    private String studentName;

    @Column(name = "Subject", nullable = false, length = 50)
    private String subject;

    @Column(name = "Marks", nullable = false)
    private Integer marks;

    @Column(name = "ExamDate", nullable = false)
    private LocalDate examDate;

    public StudentMark() {
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer v) {
        studentId = v;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String v) {
        studentName = v;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String v) {
        subject = v;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer v) {
        marks = v;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate v) {
        examDate = v;
    }

}