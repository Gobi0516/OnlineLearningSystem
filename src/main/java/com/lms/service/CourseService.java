package com.lms.service;

import com.lms.entity.Course;
import com.lms.entity.Student;
import java.util.List;
import java.util.Optional;

public interface CourseService {
    
    Course saveCourse(Course course);
    
    Optional<Course> findById(Long id);
    
    Optional<Course> findByCourseCode(String courseCode);
    
    List<Course> findAllCourses();
    
    List<Course> findByInstructorId(Long instructorId);
    
    List<Course> findByStatus(Course.CourseStatus status);
    
    List<Course> findByCourseNameOrDescriptionContaining(String searchTerm);
    
    List<Course> findByStudentId(Long studentId);
    
    List<Course> findAvailableCourses();
    
    Course updateCourse(Course course);
    
    void deleteCourse(Long id);
    
    void updateCourseStatus(Long courseId, Course.CourseStatus status);
    
    List<Student> getCourseStudents(Long courseId);
    
    int getCurrentEnrollment(Long courseId);
    
    boolean isCourseEnrollmentFull(Long courseId);
    
    boolean existsByCourseCode(String courseCode);
    
    Long countByStatus(Course.CourseStatus status);
}