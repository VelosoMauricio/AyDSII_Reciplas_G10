package com.example.demo.dto.Nasa;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Camera(
        long id,
        String name,
        @JsonProperty("rover_id") long roverId,
        @JsonProperty("full_name") String fullName
) {}
