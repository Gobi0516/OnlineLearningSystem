package com.lms.repository;

import com.lms.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {
    
    Optional<Instructor> findByEmployeeId(String employeeId);
    
    Optional<Instructor> findByEmail(String email);
    
    Boolean existsByEmployeeId(String employeeId);
    
    List<Instructor> findByDepartment(String department);
    
    @Query("SELECT i FROM Instructor i WHERE i.firstName LIKE %:name% OR i.lastName LIKE %:name%")
    List<Instructor> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT i FROM Instructor i WHERE i.specialization LIKE %:specialization%")
    List<Instructor> findBySpecializationContaining(@Param("specialization") String specialization);
    
    @Query("SELECT COUNT(i) FROM Instructor i WHERE i.isActive = true")
    Long countActiveInstructors();
}