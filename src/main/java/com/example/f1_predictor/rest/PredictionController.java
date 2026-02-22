package com.example.f1_predictor.rest;

import com.example.f1_predictor.dto.PoleOutputDTO;
import com.example.f1_predictor.enums.GrandPrix;
import com.example.f1_predictor.service.PredictionService;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Pole position", description = "Predicting pole position")
@SecurityRequirements
@CrossOrigin
@RestController
@RequestMapping("/api/prediction")
@AllArgsConstructor
public class PredictionController {

    private final PredictionService predictionService;

    @GetMapping("/pole/{year}/{grandPrix}")
    PoleOutputDTO getPolePosition(@PathVariable GrandPrix grandPrix,
                                  @PathVariable int year) {
        return predictionService.predictCurrentRacePole(year, grandPrix);
    }
}
