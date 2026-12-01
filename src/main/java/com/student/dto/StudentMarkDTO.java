package com.student.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class StudentMarkDTO {

    private Integer studentId;

    @NotBlank(message = "Student name is required")
    @Size(min = 2, max = 100, message = "Student name must contain 2-100 characters")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Student name may contain letters and spaces only")
    private String studentName;

    @NotBlank(message = "Subject cannot be blank")
    @Size(min = 2, max = 50, message = "Subject must contain 2-50 characters")
    private String subject;

    @NotNull(message = "Marks are required")
    @Min(value = 0, message = "Marks must be 0-100")
    @Max(value = 100, message = "Marks must be 0-100")
    private Integer marks;

    @NotNull(message = "Exam date is required")
    private LocalDate examDate;

    public StudentMarkDTO() {
    }

    public StudentMarkDTO(Integer id, String n, String s, Integer m, LocalDate d) {
        studentId = id;
        studentName = n;
        subject = s;
        marks = m;
        examDate = d;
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

    public String getResult() {

        if (marks == null)
            return "";

        if (marks >= 75)
            return "Distinction";

        if (marks >= 60)
            return "First Class";

        if (marks >= 35)
            return "Pass";

        return "Fail";

    }

}