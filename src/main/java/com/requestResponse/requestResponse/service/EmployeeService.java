package com.requestResponse.requestResponse.service;

import com.requestResponse.requestResponse.dto.EmployeeRequest;
import com.requestResponse.requestResponse.dto.EmployeeResponse;
import com.requestResponse.requestResponse.model.Employee;
import com.requestResponse.requestResponse.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repository;


    public EmployeeResponse saveEmployee(EmployeeRequest request) {
        // Convert request DTO → Entity
        Employee emp = new Employee();
        emp.setEmpName(request.getEmpName());
        emp.setEmpDept(request.getEmpDept());
        emp.setEmpDesignation(request.getEmpDesignation());

        Employee saved = repository.save(emp);

        // Convert Entity → Response DTO
        EmployeeResponse response = new EmployeeResponse();
        response.setEmpId(saved.getEmpId());
        response.setEmpName(saved.getEmpName());
        response.setEmpDept(saved.getEmpDept());
        response.setEmpDesignation(request.getEmpDesignation());
        return response;
    }

    //muvilash
    public EmployeeResponse getEmployeeById(Integer empId) {
        Employee emp = repository.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        EmployeeResponse response = new EmployeeResponse();
        response.setEmpId(emp.getEmpId());
        response.setEmpName(emp.getEmpName());
        response.setEmpDept(emp.getEmpDept());
        response.setEmpDesignation(emp.getEmpDesignation());
        return response;
    }
}
