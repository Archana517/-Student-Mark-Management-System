STUDENT MARK MANAGEMENT SYSTEM
Spring Boot 3.4.5 | Java 17 | MySQL | Eclipse Maven project

Import with Eclipse > File > Import > Maven > Existing Maven Projects.
Configure src/main/resources/application.properties with your MySQL password.
Run StudentMarkManagementApplication.java and open http://localhost:8080/

Four layers:
1 Presentation: REST API + responsive management UI.
2 Business: service interface/implementation and validations (marks 0-100, subject nonblank).
3 Persistence: JPA entity and repository custom queries.
4 Database: StudentMarks(StudentID, StudentName, Subject, Marks, ExamDate).

REST endpoints:
POST /api/v1/marks
GET /api/v1/marks
GET /api/v1/marks/{studentId}
PUT /api/v1/marks/{studentId}
DELETE /api/v1/marks/{studentId} -> 204
GET /api/v1/marks/reports/threshold?minMarks=60
GET /api/v1/marks/reports/subject?subject=Java
GET /api/v1/marks/reports/top?limit=5

UI design: Manage Student Marks, Add New Student, Delete Selected, checkboxes,
search, pagination, row-wise edit/delete, threshold, subject and top-scorer reports.
