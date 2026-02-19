package org.test.interviewapp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.test.interviewapp.dto.EmployeeDTO;
import org.test.interviewapp.entity.Employee;

import java.util.List;


public interface EmployeeService {
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    List<EmployeeDTO> findAllEmployee();
    Page<Employee> findAll(Pageable pageable);

    }
