package com.lms.repository;

import com.lms.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    
    Optional<Admin> findByAdminId(String adminId);
    
    Optional<Admin> findByEmail(String email);
    
    Boolean existsByAdminId(String adminId);
    
    List<Admin> findByDepartment(String department);
    
    List<Admin> findByAdminLevel(Admin.AdminLevel adminLevel);
    
    @Query("SELECT a FROM Admin a WHERE a.firstName LIKE %:name% OR a.lastName LIKE %:name%")
    List<Admin> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT COUNT(a) FROM Admin a WHERE a.isActive = true")
    Long countActiveAdmins();
}