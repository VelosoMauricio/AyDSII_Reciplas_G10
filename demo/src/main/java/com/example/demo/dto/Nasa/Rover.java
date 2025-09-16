package com.example.demo.dto.Nasa;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Rover(
        long id,
        String name,
        @JsonProperty("landing_date") LocalDate landingDate,
        @JsonProperty("launch_date") LocalDate launchDate,
        String status
) {}