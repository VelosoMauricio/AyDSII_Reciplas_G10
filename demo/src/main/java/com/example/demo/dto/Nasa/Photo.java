package com.example.demo.dto.Nasa;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Photo(
        long id,
        int sol,
        Camera camera,
        String img_src,
        @JsonProperty("earth_date") LocalDate earthDate,
        Rover rover
) {}