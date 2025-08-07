package com.lms.service.impl;

import com.lms.entity.Course;
import com.lms.entity.Instructor;
import com.lms.repository.CourseRepository;
import com.lms.repository.InstructorRepository;
import com.lms.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class InstructorServiceImpl implements InstructorService {
    
    @Autowired
    private InstructorRepository instructorRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public Instructor saveInstructor(Instructor instructor) {
        // Encode password before saving
        instructor.setPassword(passwordEncoder.encode(instructor.getPassword()));
        return instructorRepository.save(instructor);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Instructor> findById(Long id) {
        return instructorRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Instructor> findByEmployeeId(String employeeId) {
        return instructorRepository.findByEmployeeId(employeeId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Instructor> findByEmail(String email) {
        return instructorRepository.findByEmail(email);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Instructor> findByDepartment(String department) {
        return instructorRepository.findByDepartment(department);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Instructor> findByNameContaining(String name) {
        return instructorRepository.findByNameContaining(name);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Instructor> findBySpecializationContaining(String specialization) {
        return instructorRepository.findBySpecializationContaining(specialization);
    }
    
    @Override
    public Instructor updateInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }
    
    @Override
    public void deleteInstructor(Long id) {
        instructorRepository.deleteById(id);
    }
    
    @Override
    public void assignCourseToInstructor(Long instructorId, Long courseId) {
        Optional<Instructor> instructorOpt = instructorRepository.findById(instructorId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        
        if (instructorOpt.isPresent() && courseOpt.isPresent()) {
            Instructor instructor = instructorOpt.get();
            Course course = courseOpt.get();
            
            instructor.addCourse(course);
            instructorRepository.save(instructor);
        } else {
            throw new RuntimeException("Instructor or Course not found");
        }
    }
    
    @Override
    public void removeCourseFromInstructor(Long instructorId, Long courseId) {
        Optional<Instructor> instructorOpt = instructorRepository.findById(instructorId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        
        if (instructorOpt.isPresent() && courseOpt.isPresent()) {
            Instructor instructor = instructorOpt.get();
            Course course = courseOpt.get();
            
            instructor.removeCourse(course);
            instructorRepository.save(instructor);
        } else {
            throw new RuntimeException("Instructor or Course not found");
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> getInstructorCourses(Long instructorId) {
        Optional<Instructor> instructorOpt = instructorRepository.findById(instructorId);
        if (instructorOpt.isPresent()) {
            return instructorOpt.get().getCourses().stream().collect(Collectors.toList());
        }
        return List.of();
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmployeeId(String employeeId) {
        return instructorRepository.existsByEmployeeId(employeeId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long countActiveInstructors() {
        return instructorRepository.countActiveInstructors();
    }
}