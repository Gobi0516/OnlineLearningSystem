package com.lms.service.impl;

import com.lms.entity.Course;
import com.lms.entity.Student;
import com.lms.repository.CourseRepository;
import com.lms.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Override
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Course> findByCourseCode(String courseCode) {
        return courseRepository.findByCourseCode(courseCode);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> findAllCourses() {
        return courseRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> findByInstructorId(Long instructorId) {
        return courseRepository.findByInstructorId(instructorId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> findByStatus(Course.CourseStatus status) {
        return courseRepository.findByStatus(status);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> findByCourseNameOrDescriptionContaining(String searchTerm) {
        return courseRepository.findByCourseNameOrDescriptionContaining(searchTerm);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> findByStudentId(Long studentId) {
        return courseRepository.findByStudentId(studentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> findAvailableCourses() {
        return courseRepository.findAvailableCourses();
    }
    
    @Override
    public Course updateCourse(Course course) {
        return courseRepository.save(course);
    }
    
    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
    
    @Override
    public void updateCourseStatus(Long courseId, Course.CourseStatus status) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            course.setStatus(status);
            courseRepository.save(course);
        } else {
            throw new RuntimeException("Course not found with id: " + courseId);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Student> getCourseStudents(Long courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isPresent()) {
            return courseOpt.get().getEnrolledStudents().stream().collect(Collectors.toList());
        }
        return List.of();
    }
    
    @Override
    @Transactional(readOnly = true)
    public int getCurrentEnrollment(Long courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        return courseOpt.map(Course::getCurrentEnrollment).orElse(0);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean isCourseEnrollmentFull(Long courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        return courseOpt.map(Course::isEnrollmentFull).orElse(false);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByCourseCode(String courseCode) {
        return courseRepository.existsByCourseCode(courseCode);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long countByStatus(Course.CourseStatus status) {
        return courseRepository.countByStatus(status);
    }
}