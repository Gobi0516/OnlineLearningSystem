package com.lms.controller;

import com.lms.entity.Course;
import com.lms.entity.Instructor;
import com.lms.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/instructors")
@CrossOrigin(origins = "*", maxAge = 3600)
public class InstructorController {
    
    @Autowired
    private InstructorService instructorService;
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        List<Instructor> instructors = instructorService.findAllInstructors();
        return ResponseEntity.ok(instructors);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or (hasRole('INSTRUCTOR') and @instructorService.findById(#id).get().username == authentication.name)")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Long id) {
        Optional<Instructor> instructor = instructorService.findById(id);
        return instructor.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/employee-id/{employeeId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Instructor> getInstructorByEmployeeId(@PathVariable String employeeId) {
        Optional<Instructor> instructor = instructorService.findByEmployeeId(employeeId);
        return instructor.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/email/{email}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Instructor> getInstructorByEmail(@PathVariable String email) {
        Optional<Instructor> instructor = instructorService.findByEmail(email);
        return instructor.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/department/{department}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Instructor>> getInstructorsByDepartment(@PathVariable String department) {
        List<Instructor> instructors = instructorService.findByDepartment(department);
        return ResponseEntity.ok(instructors);
    }
    
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Instructor>> searchInstructorsByName(@RequestParam String name) {
        List<Instructor> instructors = instructorService.findByNameContaining(name);
        return ResponseEntity.ok(instructors);
    }
    
    @GetMapping("/specialization")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Instructor>> searchInstructorsBySpecialization(@RequestParam String specialization) {
        List<Instructor> instructors = instructorService.findBySpecializationContaining(specialization);
        return ResponseEntity.ok(instructors);
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Instructor> createInstructor(@Valid @RequestBody Instructor instructor) {
        try {
            if (instructorService.existsByEmployeeId(instructor.getEmployeeId())) {
                return ResponseEntity.badRequest().build();
            }
            Instructor savedInstructor = instructorService.saveInstructor(instructor);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedInstructor);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or (hasRole('INSTRUCTOR') and @instructorService.findById(#id).get().username == authentication.name)")
    public ResponseEntity<Instructor> updateInstructor(@PathVariable Long id, @Valid @RequestBody Instructor instructorDetails) {
        Optional<Instructor> instructorOptional = instructorService.findById(id);
        if (instructorOptional.isPresent()) {
            Instructor instructor = instructorOptional.get();
            instructor.setFirstName(instructorDetails.getFirstName());
            instructor.setLastName(instructorDetails.getLastName());
            instructor.setEmail(instructorDetails.getEmail());
            instructor.setPhoneNumber(instructorDetails.getPhoneNumber());
            instructor.setDepartment(instructorDetails.getDepartment());
            instructor.setSpecialization(instructorDetails.getSpecialization());
            instructor.setBio(instructorDetails.getBio());
            
            Instructor updatedInstructor = instructorService.updateInstructor(instructor);
            return ResponseEntity.ok(updatedInstructor);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        if (instructorService.findById(id).isPresent()) {
            instructorService.deleteInstructor(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/{instructorId}/assign-course/{courseId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> assignCourseToInstructor(@PathVariable Long instructorId, @PathVariable Long courseId) {
        try {
            instructorService.assignCourseToInstructor(instructorId, courseId);
            return ResponseEntity.ok("Course assigned to instructor successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/{instructorId}/remove-course/{courseId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> removeCourseFromInstructor(@PathVariable Long instructorId, @PathVariable Long courseId) {
        try {
            instructorService.removeCourseFromInstructor(instructorId, courseId);
            return ResponseEntity.ok("Course removed from instructor successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/{instructorId}/courses")
    @PreAuthorize("hasRole('ADMIN') or (hasRole('INSTRUCTOR') and @instructorService.findById(#instructorId).get().username == authentication.name)")
    public ResponseEntity<List<Course>> getInstructorCourses(@PathVariable Long instructorId) {
        List<Course> courses = instructorService.getInstructorCourses(instructorId);
        return ResponseEntity.ok(courses);
    }
    
    @GetMapping("/count")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Long> getActiveInstructorCount() {
        Long count = instructorService.countActiveInstructors();
        return ResponseEntity.ok(count);
    }
}