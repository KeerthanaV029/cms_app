package com.cms.dto;

import com.cms.enums.IncidentType;

public record CountIncidentByTypeJpqlDto(
        IncidentType type,
        long num
) {
}
