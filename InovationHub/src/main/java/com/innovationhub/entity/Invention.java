package com.innovationhub.entity;

import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;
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
@Table(name = "inventions")
public class Invention {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 5000)
    private String description;

    private String category;

    private String targetMarket; // B2B, B2C, INDUSTRIAL

    private Integer innovationLevel; // 1–10

    private Integer productionComplexity; // 1–10

    private Integer scalabilityScore; // 1–10

    private Boolean hasPatentPotential;

    private Double estimatedCost;

    @ManyToOne
    private User inventor;

    private LocalDateTime createdAt = LocalDateTime.now();
}
