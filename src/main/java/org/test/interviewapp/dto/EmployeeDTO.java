package org.test.interviewapp.dto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.test.interviewapp.entity.Department;

@Getter
@Setter
public class EmployeeDTO {

    private Long employeeId;
    private String name;
    private String email;
    private Long empSalary;
    private Boolean empStatus;
    private Integer departmentId;
}
