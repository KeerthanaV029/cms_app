package com.cms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Scope;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Project
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Column(nullable = false)
    private String name;
    @Column(precision = 12, scale = 2,nullable = false)
    private BigDecimal budget;
}
