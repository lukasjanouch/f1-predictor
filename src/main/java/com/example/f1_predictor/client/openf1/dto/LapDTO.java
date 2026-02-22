package com.example.f1_predictor.client.openf1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LapDTO {

    @JsonProperty("driver_number")
    private int driverNumber;

    @JsonProperty("lap_duration")
    private Double lapDuration;

    @JsonProperty("is_pit_out_lap")
    private boolean pitOutLap;

    @JsonProperty("lap_number")
    private int lapNumber;
}
