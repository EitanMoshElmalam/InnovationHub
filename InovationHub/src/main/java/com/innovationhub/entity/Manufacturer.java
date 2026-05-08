package com.innovationhub.entity;


import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "manufacturers")
public class Manufacturer {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    private String industryType;

    private String country;

    private String city;

    private Integer capabilityLevel; // 1–10

    private Integer productionCapacity; // units/month

    private Integer techLevel; // 1–10

    private Boolean acceptsStartups;

    private String supportedCategories;

    private Double rating;


}