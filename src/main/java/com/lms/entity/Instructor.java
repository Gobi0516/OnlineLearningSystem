package com.lms.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("INSTRUCTOR")
public class Instructor extends User {
    
    @Column(name = "employee_id", unique = true)
    private String employeeId;
    
    private String department;
    
    @Column(name = "hire_date")
    private LocalDate hireDate;
    
    private String specialization;
    
    private String bio;
    
    @OneToMany(mappedBy = "instructor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Course> courses = new HashSet<>();
    
    // Constructors
    public Instructor() {
        super();
        setRole(Role.INSTRUCTOR);
        this.hireDate = LocalDate.now();
    }
    
    public Instructor(String username, String email, String password, String firstName, String lastName, String employeeId, String department) {
        super(username, email, password, firstName, lastName, Role.INSTRUCTOR);
        this.employeeId = employeeId;
        this.department = department;
        this.hireDate = LocalDate.now();
    }
    
    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    
    public Set<Course> getCourses() { return courses; }
    public void setCourses(Set<Course> courses) { this.courses = courses; }
    
    // Helper methods
    public void addCourse(Course course) {
        this.courses.add(course);
        course.setInstructor(this);
    }
    
    public void removeCourse(Course course) {
        this.courses.remove(course);
        course.setInstructor(null);
    }
}