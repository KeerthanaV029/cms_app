package com.cms.service;

import com.cms.dto.EmployeeProjRespDto;
import com.cms.mapper.EmployeeProjMapper;
import com.cms.model.Employee;
import com.cms.model.Employee_Project;
import com.cms.model.Project;
import com.cms.repository.EmployeeProjectRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeProjectService
{
    private final EmployeeService employeeService;
    private final ProjectService projectService;
    private EmployeeProjMapper employeeProjMapper;
    public EmployeeProjectRepository employeeProjectRepository;
    public void addEmployeeProject(int employeeId, int projectId, EmployeeProjRespDto dto)
    {
        Employee employee = employeeService.getById(employeeId);
        Project project= projectService.getById(projectId);
        Employee_Project employee_project= employeeProjMapper.mapDtoToEntity(dto);
        employee_project.setEmployee(employee);
        employee_project.setProject(project);
        employeeProjectRepository.save(employee_project);
    }
}
