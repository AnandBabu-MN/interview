package org.test.interviewapp.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import org.test.interviewapp.dto.EmployeeDTO;
import org.test.interviewapp.entity.Employee;
import org.test.interviewapp.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/v1/employee")
@Slf4j
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping(value = "/create")
    public EmployeeDTO createEmployee(@RequestBody EmployeeDTO employeeDTO) {
        log.info("Creating an employee...");
        return employeeService.createEmployee(employeeDTO);
    }

    @GetMapping(value = "/listAll")
    public List<EmployeeDTO> findAll() {
        log.info("calling to Emp Service..");
        return employeeService.findAllEmployee();
    }

    @GetMapping(value = "/listAll/paginated")
    public List<EmployeeDTO> findAll(@RequestBody(required = false) Pageable pageable) {
        log.info("calling to Emp Service..");
        return employeeService.findAllEmployee();
    }

    @GetMapping(value = "/listAll/paginated")
    public Page<Employee> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending) {

        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return employeeService.findAll(pageable);
    }

}
