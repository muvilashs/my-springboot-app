package com.requestResponse.requestResponse.repository;

import com.requestResponse.requestResponse.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
