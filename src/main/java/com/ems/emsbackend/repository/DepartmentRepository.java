package com.ems.emsbackend.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.ems.emsbackend.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
