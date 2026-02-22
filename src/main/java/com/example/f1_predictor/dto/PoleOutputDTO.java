package com.example.f1_predictor.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PoleOutputDTO {

    private String poleLapTime; // ve formátu "MM:SS.sss"
    private int year;
    private String grandPrix;
}
