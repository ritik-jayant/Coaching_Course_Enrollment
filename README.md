Coaching Course Enrollment System

A robust Spring Boot application with MySQL backend for managing courses, enrollments, and payments.
JWT-based authentication with role-based access control (Admin, Teacher, Student)
Comprehensive course management with CRUD operations and teacher assignments
Student enrollment tracking with personalized dashboards
Fee and installment management with status reporting
Clean layered architecture (Controller → Service → Repository → Entity) for maintainability and scalability

Features – 
1. Authentication & Authorization
JWT-based secure login and signup
Role-based access control for Admin, Teacher, and Student
Password hashing with BCrypt for secure storage

2. Admin Dashboard
Create, update, and delete courses
Assign teachers to courses
View all users, roles, and enrollment reports
Track student payments and overdue installments

3. Teacher Dashboard
View assigned courses
Access list of enrolled students per course
Monitor student progress and enrollment status

4. Student Dashboard
Browse and enroll in available courses
Track enrollment status (Active, Completed, Cancelled)
View fee status and payment history
Manage installment payments

5. Course Management
CRUD operations for courses
Course details: title, description, fee
Link teachers to courses for easy management

6. Enrollment Management
Students enroll in courses seamlessly
Tracks enrollment date, course status
Connects students with courses and payments

7. Fee & Payment Management
Support multiple installments per course
Track payment status: Paid / Pending
Generate reports for total paid, pending, or overdue fees

8. Technical & Architectural Highlights
Spring Boot 3.5.x + MySQL + Spring Data JPA
Layered architecture: Controller → Service → Repository → Entity
DTOs for clean data transfer
Exception handling with custom exceptions and global handler
Easily extendable and maintainable
