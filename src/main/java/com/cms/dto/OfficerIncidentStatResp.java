package com.cms.dto;

import java.util.List;

public record OfficerIncidentStatResp(
        String title,
        List<String> label,
        List<Long> data
) {
}
//fields based on how UI looks
