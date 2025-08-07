package com.lms.repository;

import com.lms.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    
    List<Lesson> findByCourseId(Long courseId);
    
    List<Lesson> findByCourseIdOrderByLessonOrder(Long courseId);
    
    List<Lesson> findByType(Lesson.LessonType type);
    
    @Query("SELECT l FROM Lesson l WHERE l.course.id = :courseId AND l.type = :type")
    List<Lesson> findByCourseIdAndType(@Param("courseId") Long courseId, 
                                     @Param("type") Lesson.LessonType type);
    
    @Query("SELECT l FROM Lesson l WHERE l.title LIKE %:title%")
    List<Lesson> findByTitleContaining(@Param("title") String title);
    
    @Query("SELECT COUNT(l) FROM Lesson l WHERE l.course.id = :courseId")
    Long countByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT SUM(l.duration) FROM Lesson l WHERE l.course.id = :courseId")
    Integer sumDurationByCourseId(@Param("courseId") Long courseId);
}