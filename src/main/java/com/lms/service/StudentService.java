package com.lms.service;

import com.lms.entity.Course;
import com.lms.entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    
    Student saveStudent(Student student);
    
    Optional<Student> findById(Long id);
    
    Optional<Student> findByStudentId(String studentId);
    
    Optional<Student> findByEmail(String email);
    
    List<Student> findAllStudents();
    
    List<Student> findByNameContaining(String name);
    
    List<Student> findByCourseId(Long courseId);
    
    Student updateStudent(Student student);
    
    void deleteStudent(Long id);
    
    void enrollStudentInCourse(Long studentId, Long courseId);
    
    void unenrollStudentFromCourse(Long studentId, Long courseId);
    
    List<Course> getStudentCourses(Long studentId);
    
    boolean existsByStudentId(String studentId);
    
    Long countActiveStudents();
}