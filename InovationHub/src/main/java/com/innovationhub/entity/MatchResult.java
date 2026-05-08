package com.innovationhub.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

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
@Table(name = "matches")
public class MatchResult {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long inventionId;

    private Long manufacturerId;

    private Integer score;

    @Column(length = 2000)
    private String reasoning;

    private String status;
    // NEW, CONTACTED, ACCEPTED, REJECTED

    private LocalDateTime createdAt = LocalDateTime.now();
}
