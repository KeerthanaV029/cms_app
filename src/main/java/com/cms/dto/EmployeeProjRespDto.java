package com.cms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EmployeeProjRespDto
        (@NotNull(message = "This field is mandatory")
        LocalDate allottedDate,
        @NotNull(message = "This field is mandatory")
        @NotBlank(message = "This field is mandatory")
        String roleDetails,
        @NotNull(message = "This field is mandatory")
        @NotBlank(message = "This field is mandatory")
        String duration
) {
}
