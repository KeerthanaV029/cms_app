package com.cms.dto;


public record OfficerIncidentStatJpqlDto(
        String name,
        long numberOfIncidents
) {
}
//values we get from the group by Jpql query