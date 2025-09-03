package com.requestResponse.requestResponse.controller;

import com.requestResponse.requestResponse.dto.EmployeeRequest;
import com.requestResponse.requestResponse.dto.EmployeeResponse;
import com.requestResponse.requestResponse.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@RequestBody EmployeeRequest request) {
        EmployeeResponse response = service.saveEmployee(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{empId}")
    public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable Integer empId) {
        EmployeeResponse response = service.getEmployeeById(empId);
        return ResponseEntity.ok(response);
    }
}
