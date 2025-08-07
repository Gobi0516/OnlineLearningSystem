package com.lms.service;

import com.lms.entity.Course;
import com.lms.entity.Instructor;
import java.util.List;
import java.util.Optional;

public interface InstructorService {
    
    Instructor saveInstructor(Instructor instructor);
    
    Optional<Instructor> findById(Long id);
    
    Optional<Instructor> findByEmployeeId(String employeeId);
    
    Optional<Instructor> findByEmail(String email);
    
    List<Instructor> findAllInstructors();
    
    List<Instructor> findByDepartment(String department);
    
    List<Instructor> findByNameContaining(String name);
    
    List<Instructor> findBySpecializationContaining(String specialization);
    
    Instructor updateInstructor(Instructor instructor);
    
    void deleteInstructor(Long id);
    
    void assignCourseToInstructor(Long instructorId, Long courseId);
    
    void removeCourseFromInstructor(Long instructorId, Long courseId);
    
    List<Course> getInstructorCourses(Long instructorId);
    
    boolean existsByEmployeeId(String employeeId);
    
    Long countActiveInstructors();
}