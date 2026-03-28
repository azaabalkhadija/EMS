package com.ems.emsbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.ems.emsbackend.model.Employee;
import com.ems.emsbackend.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    // Get all employees
    public List<Employee> getAll() {
        return repo.findAll();
    }

    // Get employee by id
    public Employee getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Create or update employee
    public Employee save(Employee e) {
        return repo.save(e);
    }

    // Delete employee
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
