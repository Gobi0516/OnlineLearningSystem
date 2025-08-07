package com.lms.service.impl;

import com.lms.entity.Enrollment;
import com.lms.repository.EnrollmentRepository;
import com.lms.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    @Override
    public Enrollment saveEnrollment(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Enrollment> findById(Long id) {
        return enrollmentRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Enrollment> findByStudentId(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Enrollment> findByCourseId(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Enrollment> findByStatus(Enrollment.EnrollmentStatus status) {
        return enrollmentRepository.findByStatus(status);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId) {
        return enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Enrollment> findByStudentIdAndStatus(Long studentId, Enrollment.EnrollmentStatus status) {
        return enrollmentRepository.findByStudentIdAndStatus(studentId, status);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Enrollment> findByCourseIdAndStatus(Long courseId, Enrollment.EnrollmentStatus status) {
        return enrollmentRepository.findByCourseIdAndStatus(courseId, status);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Enrollment> findByEnrollmentDateBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return enrollmentRepository.findByEnrollmentDateBetween(startDate, endDate);
    }
    
    @Override
    public Enrollment updateEnrollment(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }
    
    @Override
    public void deleteEnrollment(Long id) {
        enrollmentRepository.deleteById(id);
    }
    
    @Override
    public void updateEnrollmentStatus(Long enrollmentId, Enrollment.EnrollmentStatus status) {
        Optional<Enrollment> enrollmentOpt = enrollmentRepository.findById(enrollmentId);
        if (enrollmentOpt.isPresent()) {
            Enrollment enrollment = enrollmentOpt.get();
            enrollment.setStatus(status);
            enrollmentRepository.save(enrollment);
        } else {
            throw new RuntimeException("Enrollment not found with id: " + enrollmentId);
        }
    }
    
    @Override
    public void updateEnrollmentGrade(Long enrollmentId, Double grade) {
        Optional<Enrollment> enrollmentOpt = enrollmentRepository.findById(enrollmentId);
        if (enrollmentOpt.isPresent()) {
            Enrollment enrollment = enrollmentOpt.get();
            enrollment.setGrade(grade);
            enrollmentRepository.save(enrollment);
        } else {
            throw new RuntimeException("Enrollment not found with id: " + enrollmentId);
        }
    }
    
    @Override
    public void completeEnrollment(Long enrollmentId, Double grade) {
        Optional<Enrollment> enrollmentOpt = enrollmentRepository.findById(enrollmentId);
        if (enrollmentOpt.isPresent()) {
            Enrollment enrollment = enrollmentOpt.get();
            enrollment.setStatus(Enrollment.EnrollmentStatus.COMPLETED);
            enrollment.setGrade(grade);
            enrollment.setCompletionDate(LocalDateTime.now());
            enrollmentRepository.save(enrollment);
        } else {
            throw new RuntimeException("Enrollment not found with id: " + enrollmentId);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public Double getAverageGradeByCourseId(Long courseId) {
        return enrollmentRepository.findAverageGradeByCourseId(courseId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long countByStatus(Enrollment.EnrollmentStatus status) {
        return enrollmentRepository.countByStatus(status);
    }
}