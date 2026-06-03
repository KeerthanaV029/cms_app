package com.cms.dto;

import com.cms.enums.IncidentStatus;
import com.cms.enums.IncidentType;

public record IncidentSuspectDto (
        IncidentType incidentType,
        IncidentStatus incidentStatus,
        String progressDetails,
        String suspectName,
        String suspectContact,
        int suspectId
){
}
