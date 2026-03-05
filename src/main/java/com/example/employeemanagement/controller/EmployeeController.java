package com.example.employeemanagement.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.service.EmployeeService;
import com.example.employeemanagement.service.FileService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;
    private final FileService fileService;

    public EmployeeController(EmployeeService service, FileService fileService) {
        this.service = service;
        this.fileService = fileService;
    }

    // =========================
    // CREATE EMPLOYEE
    // =========================
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }

    // =========================
    // GET ALL EMPLOYEES
    // =========================
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    // =========================
    // GET EMPLOYEE BY ID
    // =========================
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    // =========================
    // UPDATE EMPLOYEE
    // =========================
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        return service.updateEmployee(id, employee);
    }

    // =========================
    // DELETE EMPLOYEE
    // =========================
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    // =========================
    // PAGINATION
    // =========================
    @GetMapping("/pagination")
    public Page<Employee> getEmployeesWithPagination(
            @RequestParam int page,
            @RequestParam int size) {

        return service.getEmployeesWithPagination(page, size);
    }

    // =========================
    // SORTING
    // =========================
    @GetMapping("/sorting/{field}")
    public List<Employee> getEmployeesWithSorting(@PathVariable String field) {
        return service.getEmployeesWithSorting(field);
    }

    // =========================
    // FILE UPLOAD
    // =========================
    @PostMapping("/{id}/upload")
    public String uploadFile(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        return fileService.uploadFile(id, file);
    }

    // =========================
    // FILE DOWNLOAD (FROM DATABASE)
    // =========================
    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long id) {

        Employee employee = service.getEmployeeById(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + employee.getFileName() + "\"")
                .header(HttpHeaders.CONTENT_TYPE, employee.getFileType())
                .body(employee.getData());
    }
}