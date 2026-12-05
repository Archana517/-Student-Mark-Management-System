
# Student Mark Management System

A web-based application developed to manage student examination records efficiently using Spring Boot, Java, and MySQL.

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-3.4.5-brightgreen?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/MySQL-Database-blue?style=for-the-badge&logo=mysql" />
  <img src="https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven" />
</p>

---

## 1. Project Overview

The Student Mark Management System is a web application designed to simplify the process of managing student examination marks.

The application allows users to add, view, update, delete, and search student records. It also provides mark analysis features such as minimum marks, subject-wise marks, and top student records.

The system uses Spring Boot for backend development and MySQL for database management.

## 2. Objectives

- To reduce manual work in student mark management.
- To maintain student examination records efficiently.
- To provide easy access to student marks.
- To perform searching and mark analysis.
- To ensure accurate and organized data storage.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot 3.4.5 | Application development |
| Spring Data JPA | Database operations |
| MySQL | Database management |
| HTML5 | Web page structure |
| CSS3 | User interface styling |
| JavaScript | Frontend interactions |
| Maven | Dependency management |
| Eclipse IDE | Development environment |

## 4. Key Features

- **Add Student:** Add student details and examination marks.
- **View Students:** Display all student records.
- **Update Student:** Modify existing student information.
- **Delete Student:** Remove student records.
- **Search Records:** Search by student name or subject.
- **Minimum Marks:** Retrieve minimum marks.
- **Subject-wise Marks:** Search marks based on subject.
- **Top Students:** Retrieve top student records.
- **Validation:** Validate student details and marks.

## 5. Application Screenshots

### 5.1 Home Page
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20212130.png" width="85%" />
</p>

### 5.2 Student Details
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20212421.png" width="85%" />
</p>

### 5.3 Add Student Marks
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20212529.png" width="85%" />
</p>

### 5.4 Student Records
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20213838.png" width="85%" />
</p>

### 5.5 Update Student Marks
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20213901.png" width="85%" />
</p>

### 5.6 Delete Student Records
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20214016.png" width="85%" />
</p>

### 5.7 Search Student Records
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20214117.png" width="85%" />
</p>

### 5.8 Application Output
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20215339.png" width="85%" />
</p>

### 5.9 Subject-wise Marks
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20215414.png" width="85%" />
</p>

### 5.10 Minimum Marks
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20215506.png" width="85%" />
</p>

### 5.11 Top Student Records
<p align="center">
  <img src="https://raw.githubusercontent.com/Archana517/-Student-Mark-Management-System/main/Screenshot%202026-12-03%20215536.png" width="85%" />
</p>

## 6. Database Details

**Database Name:** `student_marks_db`

**Table:** `student_marks`

| Field | Description |
|---|---|
| StudentID | Unique student identification |
| StudentName | Student name |
| Subject | Subject name |
| Marks | Examination marks |
| ExamDate | Examination date |

## 7. Installation and Execution

### Prerequisites

- Java JDK 17
- Eclipse IDE
- MySQL Server
- MySQL Workbench
- Maven

### Steps to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/Archana517/-Student-Mark-Management-System.git
   ```

2. Open the project in Eclipse IDE.
3. Configure MySQL database credentials in `application.properties`.
4. Create the database `student_marks_db`.
5. Update Maven dependencies.
6. Run the Spring Boot application.
7. Open your browser and access:

   ```text
   http://localhost:8080
   ```

## 8. Project Outcomes

- Simplifies student examination record management.
- Provides efficient CRUD operations.
- Improves data organization and accessibility.
- Supports student mark searching and analysis.
- Reduces manual record maintenance.

## 9. Future Enhancements

- Student login and authentication.
- Admin dashboard.
- Download student mark reports as PDF.
- Graphical representation of student performance.
- Role-based access control.

## 10. Author

**Archana**

Department of Computer Science and Engineering  
Alva's Institute of Engineering and Technology, Moodbidri.

**GitHub:** [Archana517](https://github.com/Archana517)

---

<p align="center">
  <b>Student Mark Management System</b><br>
  Developed as an academic project.
</p>

Deployment Link -[ student-mark-management-system-production-804f6c29.up.railway.app](https://student-mark-management-system-production-804f6c29.up.railway.app/)
