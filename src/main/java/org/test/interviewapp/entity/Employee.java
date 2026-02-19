package org.test.interviewapp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Table(name = "employee_details")
@Data
public class Employee {
//    id, name, email, salary, status.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "name")
    private String name;
    @Column(name = "email")
    private String email;
    @Column(name = "salary")
    private Long empSalary;
    @Column(name = "status")
    private Boolean empStatus;

    @ManyToOne
    @JoinColumn(name = "department_id")
    Department departmentId;

}
