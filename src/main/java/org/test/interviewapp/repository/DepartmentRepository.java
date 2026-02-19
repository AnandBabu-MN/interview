package org.test.interviewapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.interviewapp.InterviewAppApplication;
import org.test.interviewapp.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
