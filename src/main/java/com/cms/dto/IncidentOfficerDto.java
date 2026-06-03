package com.cms.dto;

import com.cms.enums.IncidentStatus;
import com.cms.enums.IncidentType;
import com.cms.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

public record IncidentOfficerDto(
        int incidentId, IncidentType incidentType,
        IncidentStatus incidentStatus, Instant updatedAt, int officerId,
                String officerName,  String username
) {
}
