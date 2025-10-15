// src/main/java/com/kamaro/employeeapp/repository/EmployeeRepository.java
package com.kamaro.employeeapp.repository;

import com.kamaro.employeeapp.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}