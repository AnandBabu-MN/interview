package org.test.interviewapp.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.test.interviewapp.dto.EmployeeDTO;
import org.test.interviewapp.entity.Employee;
import org.test.interviewapp.repository.EmployeeRepository;
import org.test.interviewapp.service.EmployeeService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = modelMapper.map(employeeDTO, Employee.class);
        try {
            employeeRepository.save(employee);
            log.info("Employee created");
        } catch (Exception e) {
            log.error("Unable to create an employee :" +e.getMessage());
            throw new ServiceException("Unable to save Employee  : " + e.getMessage());
        }
        return employeeDTO;
    }

    @Override
    public List<EmployeeDTO> findAllEmployee() {
        log.info("Fetching all employees");
        return employeeRepository.findAll().stream().map(map -> modelMapper.map(map, EmployeeDTO.class)).toList();
    }

    @Override
    public Page<Employee> findAll(Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }
}
