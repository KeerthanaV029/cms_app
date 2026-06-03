package com.cms.controller;

import com.cms.model.Project;
import com.cms.service.ProjectService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/project")
public class ProjectController
{
    private ProjectService projectService;
    @GetMapping("/getByProjectId/{Id}")
    public Project getById(@PathVariable @Valid int Id)
    {
        return projectService.getById(Id);
    }
}
