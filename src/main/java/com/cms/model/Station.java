package com.cms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

@Entity
@Getter
@Setter
public class Station
{
    @Id
    @GeneratedValue
    private int id;
    private String stationTitle;
    private String address;
    @ManyToOne
    private StationHead stationHead;
}
