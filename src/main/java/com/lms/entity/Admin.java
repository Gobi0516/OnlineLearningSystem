package com.lms.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {
    
    @Column(name = "admin_id", unique = true)
    private String adminId;
    
    @Column(name = "hire_date")
    private LocalDate hireDate;
    
    private String department;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "admin_level")
    private AdminLevel adminLevel;
    
    // Constructors
    public Admin() {
        super();
        setRole(Role.ADMIN);
        this.hireDate = LocalDate.now();
        this.adminLevel = AdminLevel.STANDARD;
    }
    
    public Admin(String username, String email, String password, String firstName, String lastName, String adminId) {
        super(username, email, password, firstName, lastName, Role.ADMIN);
        this.adminId = adminId;
        this.hireDate = LocalDate.now();
        this.adminLevel = AdminLevel.STANDARD;
    }
    
    // Getters and Setters
    public String getAdminId() { return adminId; }
    public void setAdminId(String adminId) { this.adminId = adminId; }
    
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public AdminLevel getAdminLevel() { return adminLevel; }
    public void setAdminLevel(AdminLevel adminLevel) { this.adminLevel = adminLevel; }
    
    public enum AdminLevel {
        STANDARD,
        SUPER_ADMIN,
        SYSTEM_ADMIN
    }
}