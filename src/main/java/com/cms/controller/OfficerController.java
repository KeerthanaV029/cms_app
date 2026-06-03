package com.cms.controller;

import com.cms.dto.OfficerIncidentStatResp;
import com.cms.dto.OfficerReqDto;
import com.cms.dto.OfficerResponseDto;
import com.cms.service.OfficerService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/officer")
@AllArgsConstructor
public class OfficerController {

    private final OfficerService officerService;

    @GetMapping("/by-station-head")
    public List<OfficerResponseDto> getOfficersByStationHead(@RequestParam  String stationHeadUsername){
        return officerService.getOfficersByStationHead(stationHeadUsername);
    }

    @PostMapping("/add")
    public void postOfficer(@RequestBody OfficerReqDto officerReqDto){
        officerService.postOfficer(officerReqDto);
    }
    //to get all incidents handled by each officer using Group by
    @GetMapping("/by-incident/stat")
    public OfficerIncidentStatResp incidentByOfficerStat()
    {
        return officerService.incidentByOfficerStat();
    }

    @PostMapping("/id/upload")
    public void upload(Principal principal,  @RequestParam("file") MultipartFile file)
        throws IOException
    {
        String username = principal.getName();
        officerService.upload(username,file);
    }



}