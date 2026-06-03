package com.cms.controller;

import com.cms.model.Employee;
import com.cms.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/employee")
public class EmployeeController
{
    private EmployeeService employeeService;
    @GetMapping("/getByEmployeeId/{empid}")
    public Employee getById(@PathVariable @Valid int empid)
    {
        return employeeService.getById(empid);
    }
}
