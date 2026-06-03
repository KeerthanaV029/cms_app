package com.cms.dto;

import com.cms.enums.IncidentType;

import java.util.List;

public record CountIncidentByTypeRespDto
        (
    String title,
    List<IncidentType> list,
    List<Long> numbers
        ){
}
