package com.lms.repository;

import com.lms.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    Optional<Course> findByCourseCode(String courseCode);
    
    Boolean existsByCourseCode(String courseCode);
    
    List<Course> findByInstructorId(Long instructorId);
    
    List<Course> findByStatus(Course.CourseStatus status);
    
    @Query("SELECT c FROM Course c WHERE c.courseName LIKE %:name% OR c.description LIKE %:name%")
    List<Course> findByCourseNameOrDescriptionContaining(@Param("name") String name);
    
    @Query("SELECT c FROM Course c JOIN c.enrolledStudents s WHERE s.id = :studentId")
    List<Course> findByStudentId(@Param("studentId") Long studentId);
    
    @Query("SELECT c FROM Course c WHERE c.credits = :credits")
    List<Course> findByCredits(@Param("credits") Integer credits);
    
    @Query("SELECT COUNT(c) FROM Course c WHERE c.status = :status")
    Long countByStatus(@Param("status") Course.CourseStatus status);
    
    @Query("SELECT c FROM Course c WHERE SIZE(c.enrolledStudents) < c.maxStudents OR c.maxStudents IS NULL")
    List<Course> findAvailableCourses();
}