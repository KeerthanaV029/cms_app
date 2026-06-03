package com.cms.repository;

import com.cms.model.Employee_Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeProjectRepository extends JpaRepository<Employee_Project, Integer> {
}
