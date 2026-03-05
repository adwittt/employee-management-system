package com.example.employeemanagement.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;

@Service
public class FileService {

    private final EmployeeRepository repository;

    public FileService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public String uploadFile(Long id, MultipartFile file) {

        try {

            Employee employee = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Employee not found"));

            employee.setFileName(file.getOriginalFilename());
            employee.setFileType(file.getContentType());
            employee.setData(file.getBytes());

            repository.save(employee);

            return "File uploaded successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Upload failed";
        }
    }
}