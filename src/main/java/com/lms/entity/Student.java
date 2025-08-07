package com.lms.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends User {
    
    @Column(name = "student_id", unique = true)
    private String studentId;
    
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    
    private String address;
    
    @Column(name = "enrollment_date")
    private LocalDate enrollmentDate;
    
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "student_courses",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> enrolledCourses = new HashSet<>();
    
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Enrollment> enrollments = new HashSet<>();
    
    // Constructors
    public Student() {
        super();
        setRole(Role.STUDENT);
        this.enrollmentDate = LocalDate.now();
    }
    
    public Student(String username, String email, String password, String firstName, String lastName, String studentId) {
        super(username, email, password, firstName, lastName, Role.STUDENT);
        this.studentId = studentId;
        this.enrollmentDate = LocalDate.now();
    }
    
    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    
    public Set<Course> getEnrolledCourses() { return enrolledCourses; }
    public void setEnrolledCourses(Set<Course> enrolledCourses) { this.enrolledCourses = enrolledCourses; }
    
    public Set<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(Set<Enrollment> enrollments) { this.enrollments = enrollments; }
    
    // Helper methods
    public void enrollInCourse(Course course) {
        this.enrolledCourses.add(course);
        course.getEnrolledStudents().add(this);
    }
    
    public void unenrollFromCourse(Course course) {
        this.enrolledCourses.remove(course);
        course.getEnrolledStudents().remove(this);
    }
}