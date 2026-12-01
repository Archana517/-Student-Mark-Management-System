# Student Mark Management System (Eclipse / Spring Boot)
Java 17, Spring Boot 3.4.5, Spring Data JPA, MySQL 8.

## Run
1. Extract ZIP.
2. Eclipse: File > Import > Maven > Existing Maven Projects; select this folder.
3. Edit `src/main/resources/application.properties`; replace `YOUR_MYSQL_PASSWORD` with your MySQL root password (or leave blank if password is blank).
4. Ensure MySQL service is running on port 3306.
5. Run `com.student.StudentMarkManagementApplication` as Java Application.
6. Open http://localhost:8080/

The database `student_marks_db` is created automatically. Hibernate creates/updates `StudentMarks`.
Schema: StudentID INT PK AUTO_INCREMENT, StudentName VARCHAR(100) NOT NULL, Subject VARCHAR(50) NOT NULL, Marks INT NOT NULL, ExamDate DATE NOT NULL.

## Four layers
Layer 1 Presentation: REST controller + responsive UI (search, pagination, checkboxes, bulk delete, add/edit/delete, reports).
Layer 2 Business: MarkService and MarkServiceImpl; marks 0-100, student name/subject nonblank.
Layer 3 Persistence: StudentMark entity, MarkRepository, custom query signatures.
Layer 4 Database: MySQL StudentMarks table.

## Required REST API
POST /api/v1/marks -> 201
GET /api/v1/marks -> 200
GET /api/v1/marks/{studentId} -> 200
PUT /api/v1/marks/{studentId} -> 200
DELETE /api/v1/marks/{studentId} -> 204
GET /api/v1/marks/reports/threshold?minMarks=60 -> 200
GET /api/v1/marks/reports/subject?subject=Java -> 200
GET /api/v1/marks/reports/top?limit=5 -> 200
Extra UI bulk delete: DELETE /api/v1/marks with {"ids":[1,2]}.

Sample POST/PUT JSON:
{"studentName":"Ananya Rao","subject":"Java","marks":88,"examDate":"2026-11-30"}

Note: ExamDate is required; use YYYY-MM-DD. Update MySQL credentials before running.

## Automatic result classification
The dashboard calculates and displays Result from marks:
- 75-100: Distinction
- 60-74: First Class
- 35-59: Pass
- 0-34: Fail

These are project default cut-offs. Change the thresholds in `StudentMarkDTO.getResult()` if your college specifies different grading rules.

## Bootstrap and validation
- Bootstrap 5.3.3 CSS and JavaScript bundle are loaded from jsDelivr CDN (internet is required for Bootstrap styling).
- Client-side validation checks student name (2-100 letters/spaces), subject (2-50 characters), whole-number marks (0-100), and required exam date.
- Server-side Jakarta Bean Validation independently checks name, subject, marks and exam date for REST requests. Invalid data returns HTTP 400.
- Client checks improve usability; server-side validation remains authoritative.
