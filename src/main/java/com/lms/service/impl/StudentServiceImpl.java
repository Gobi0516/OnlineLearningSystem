package com.lms.service.impl;

import com.lms.entity.Course;
import com.lms.entity.Enrollment;
import com.lms.entity.Student;
import com.lms.repository.CourseRepository;
import com.lms.repository.EnrollmentRepository;
import com.lms.repository.StudentRepository;
import com.lms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public Student saveStudent(Student student) {
        // Encode password before saving
        student.setPassword(passwordEncoder.encode(student.getPassword()));
        return studentRepository.save(student);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Student> findByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Student> findByNameContaining(String name) {
        return studentRepository.findByNameContaining(name);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Student> findByCourseId(Long courseId) {
        return studentRepository.findByCourseId(courseId);
    }
    
    @Override
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }
    
    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    
    @Override
    public void enrollStudentInCourse(Long studentId, Long courseId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        
        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            Student student = studentOpt.get();
            Course course = courseOpt.get();
            
            // Check if already enrolled
            Optional<Enrollment> existingEnrollment = enrollmentRepository
                .findByStudentIdAndCourseId(studentId, courseId);
            
            if (existingEnrollment.isEmpty()) {
                // Check course capacity
                if (!course.isEnrollmentFull()) {
                    // Create enrollment record
                    Enrollment enrollment = new Enrollment(student, course);
                    enrollmentRepository.save(enrollment);
                    
                    // Update many-to-many relationship
                    student.enrollInCourse(course);
                    studentRepository.save(student);
                } else {
                    throw new RuntimeException("Course enrollment is full");
                }
            } else {
                throw new RuntimeException("Student is already enrolled in this course");
            }
        } else {
            throw new RuntimeException("Student or Course not found");
        }
    }
    
    @Override
    public void unenrollStudentFromCourse(Long studentId, Long courseId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        
        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            Student student = studentOpt.get();
            Course course = courseOpt.get();
            
            // Find and update enrollment record
            Optional<Enrollment> enrollmentOpt = enrollmentRepository
                .findByStudentIdAndCourseId(studentId, courseId);
            
            if (enrollmentOpt.isPresent()) {
                Enrollment enrollment = enrollmentOpt.get();
                enrollment.setStatus(Enrollment.EnrollmentStatus.DROPPED);
                enrollmentRepository.save(enrollment);
                
                // Update many-to-many relationship
                student.unenrollFromCourse(course);
                studentRepository.save(student);
            } else {
                throw new RuntimeException("Student is not enrolled in this course");
            }
        } else {
            throw new RuntimeException("Student or Course not found");
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> getStudentCourses(Long studentId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isPresent()) {
            return studentOpt.get().getEnrolledCourses().stream().collect(Collectors.toList());
        }
        return List.of();
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByStudentId(String studentId) {
        return studentRepository.existsByStudentId(studentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long countActiveStudents() {
        return studentRepository.countActiveStudents();
    }
}