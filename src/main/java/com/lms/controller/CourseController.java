package com.lms.controller;

import com.lms.entity.Course;
import com.lms.entity.Student;
import com.lms.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CourseController {
    
    @Autowired
    private CourseService courseService;
    
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> courses = courseService.findAllCourses();
        return ResponseEntity.ok(courses);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        Optional<Course> course = courseService.findById(id);
        return course.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/code/{courseCode}")
    public ResponseEntity<Course> getCourseByCourseCode(@PathVariable String courseCode) {
        Optional<Course> course = courseService.findByCourseCode(courseCode);
        return course.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/instructor/{instructorId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('INSTRUCTOR')")
    public ResponseEntity<List<Course>> getCoursesByInstructor(@PathVariable Long instructorId) {
        List<Course> courses = courseService.findByInstructorId(instructorId);
        return ResponseEntity.ok(courses);
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('INSTRUCTOR')")
    public ResponseEntity<List<Course>> getCoursesByStatus(@PathVariable Course.CourseStatus status) {
        List<Course> courses = courseService.findByStatus(status);
        return ResponseEntity.ok(courses);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Course>> searchCourses(@RequestParam String searchTerm) {
        List<Course> courses = courseService.findByCourseNameOrDescriptionContaining(searchTerm);
        return ResponseEntity.ok(courses);
    }
    
    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('INSTRUCTOR') or hasRole('STUDENT')")
    public ResponseEntity<List<Course>> getCoursesByStudent(@PathVariable Long studentId) {
        List<Course> courses = courseService.findByStudentId(studentId);
        return ResponseEntity.ok(courses);
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<Course>> getAvailableCourses() {
        List<Course> courses = courseService.findAvailableCourses();
        return ResponseEntity.ok(courses);
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('INSTRUCTOR')")
    public ResponseEntity<Course> createCourse(@Valid @RequestBody Course course) {
        try {
            if (courseService.existsByCourseCode(course.getCourseCode())) {
                return ResponseEntity.badRequest().build();
            }
            Course savedCourse = courseService.saveCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCourse);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or (hasRole('INSTRUCTOR') and @courseService.findById(#id).get().instructor.username == authentication.name)")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @Valid @RequestBody Course courseDetails) {
        Optional<Course> courseOptional = courseService.findById(id);
        if (courseOptional.isPresent()) {
            Course course = courseOptional.get();
            course.setCourseName(courseDetails.getCourseName());
            course.setDescription(courseDetails.getDescription());
            course.setCredits(courseDetails.getCredits());
            course.setMaxStudents(courseDetails.getMaxStudents());
            course.setFee(courseDetails.getFee());
            course.setStartDate(courseDetails.getStartDate());
            course.setEndDate(courseDetails.getEndDate());
            
            Course updatedCourse = courseService.updateCourse(course);
            return ResponseEntity.ok(updatedCourse);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN') or (hasRole('INSTRUCTOR') and @courseService.findById(#id).get().instructor.username == authentication.name)")
    public ResponseEntity<String> updateCourseStatus(@PathVariable Long id, @RequestParam Course.CourseStatus status) {
        try {
            courseService.updateCourseStatus(id, status);
            return ResponseEntity.ok("Course status updated successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        if (courseService.findById(id).isPresent()) {
            courseService.deleteCourse(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/{courseId}/students")
    @PreAuthorize("hasRole('ADMIN') or hasRole('INSTRUCTOR')")
    public ResponseEntity<List<Student>> getCourseStudents(@PathVariable Long courseId) {
        List<Student> students = courseService.getCourseStudents(courseId);
        return ResponseEntity.ok(students);
    }
    
    @GetMapping("/{courseId}/enrollment/current")
    public ResponseEntity<Integer> getCurrentEnrollment(@PathVariable Long courseId) {
        int enrollment = courseService.getCurrentEnrollment(courseId);
        return ResponseEntity.ok(enrollment);
    }
    
    @GetMapping("/{courseId}/enrollment/full")
    public ResponseEntity<Boolean> isEnrollmentFull(@PathVariable Long courseId) {
        boolean isFull = courseService.isCourseEnrollmentFull(courseId);
        return ResponseEntity.ok(isFull);
    }
    
    @GetMapping("/count/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Long> getCourseCountByStatus(@PathVariable Course.CourseStatus status) {
        Long count = courseService.countByStatus(status);
        return ResponseEntity.ok(count);
    }
}