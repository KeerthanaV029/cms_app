package com.cms.dto;

public record OfficerStationHeadDto(
        int officerId,
        String officerName,
        String stationTitle,
        int stationHeadId,
        String stationHeadName
) {
}
