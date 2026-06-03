package com.cms.controller;

import com.cms.dto.EmployeeProjRespDto;
import com.cms.model.Employee_Project;
import com.cms.service.EmployeeProjectService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee/project")
@AllArgsConstructor
public class Employee_ProjectController
{
    private EmployeeProjectService employeeProjectService;
    @PostMapping("/add/{employeeId}/{projectId}")
    public void add(@PathVariable int employeeId,
                    @PathVariable int projectId,
                    @Valid @RequestBody EmployeeProjRespDto dto)
    {
        employeeProjectService.addEmployeeProject(employeeId, projectId,dto);
    }

}
