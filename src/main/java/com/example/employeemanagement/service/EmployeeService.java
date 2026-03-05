package com.example.employeemanagement.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;

@Service
public class EmployeeService {


private final EmployeeRepository repository;

// Constructor Injection (Dependency Injection)
public EmployeeService(EmployeeRepository repository) {
    this.repository = repository;
}

// =========================
// CREATE
// =========================
@CacheEvict(value = "employees", allEntries = true)
public Employee saveEmployee(Employee employee) {
    return repository.save(employee);
}

// =========================
// READ ALL (CACHED)
// =========================
@Cacheable("employees")
public List<Employee> getAllEmployees() {
    return repository.findAll();
}

// =========================
// READ BY ID
// =========================
public Employee getEmployeeById(Long id) {
    return repository.findById(id).orElseThrow(() ->
            new RuntimeException("Employee not found with id: " + id));
}

// =========================
// UPDATE
// =========================
@CacheEvict(value = "employees", allEntries = true)
public Employee updateEmployee(Long id, Employee employee) {

    Employee existing = repository.findById(id).orElseThrow(() ->
            new RuntimeException("Employee not found with id: " + id));

    existing.setEmpName(employee.getEmpName());
    existing.setEmpSal(employee.getEmpSal());
    existing.setEmail(employee.getEmail());
    existing.setDesignation(employee.getDesignation());
    existing.setAddress(employee.getAddress());

    return repository.save(existing);
}

// =========================
// DELETE
// =========================
@CacheEvict(value = "employees", allEntries = true)
public void deleteEmployee(Long id) {
    repository.deleteById(id);
}

// =========================
// PAGINATION
// =========================
public Page<Employee> getEmployeesWithPagination(int page, int size) {
    return repository.findAll(PageRequest.of(page, size));
}

// =========================
// SORTING
// =========================
public List<Employee> getEmployeesWithSorting(String field) {
    return repository.findAll(Sort.by(Sort.Direction.ASC, field));
}


}
