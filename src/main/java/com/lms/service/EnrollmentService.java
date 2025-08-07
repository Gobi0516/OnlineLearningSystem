package com.lms.service;

import com.lms.entity.Enrollment;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EnrollmentService {
    
    Enrollment saveEnrollment(Enrollment enrollment);
    
    Optional<Enrollment> findById(Long id);
    
    List<Enrollment> findByStudentId(Long studentId);
    
    List<Enrollment> findByCourseId(Long courseId);
    
    List<Enrollment> findByStatus(Enrollment.EnrollmentStatus status);
    
    Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);
    
    List<Enrollment> findByStudentIdAndStatus(Long studentId, Enrollment.EnrollmentStatus status);
    
    List<Enrollment> findByCourseIdAndStatus(Long courseId, Enrollment.EnrollmentStatus status);
    
    List<Enrollment> findByEnrollmentDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    Enrollment updateEnrollment(Enrollment enrollment);
    
    void deleteEnrollment(Long id);
    
    void updateEnrollmentStatus(Long enrollmentId, Enrollment.EnrollmentStatus status);
    
    void updateEnrollmentGrade(Long enrollmentId, Double grade);
    
    void completeEnrollment(Long enrollmentId, Double grade);
    
    Double getAverageGradeByCourseId(Long courseId);
    
    Long countByStatus(Enrollment.EnrollmentStatus status);
}