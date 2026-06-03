package com.cms.mapper;

import com.cms.dto.EmployeeProjRespDto;
import com.cms.model.Employee;
import com.cms.model.Employee_Project;
import com.cms.model.IncidentSuspect;
import org.springframework.stereotype.Component;

@Component
public class EmployeeProjMapper
{
    public Employee_Project mapDtoToEntity(EmployeeProjRespDto dto)
    {
        Employee_Project employeeProject= new Employee_Project();
        employeeProject.setAllottedDate(dto.allottedDate());
        employeeProject.setRoleDetails(dto.roleDetails());
        employeeProject.setDuration(dto.duration());
        return employeeProject;
    }
}
