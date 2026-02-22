package com.example.f1_predictor.service;

import com.example.f1_predictor.client.openf1.OpenF1Client;
import com.example.f1_predictor.dto.PoleOutputDTO;
import com.example.f1_predictor.enums.GrandPrix;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PredictionService {

    private final OpenF1Client openF1Client;

    public PoleOutputDTO predictCurrentRacePole(int year, GrandPrix grandPrix) {

        // 1️⃣ Loňský rok
        int lastYear = year - 1;

        // Loňský meeting a pole position
        int lastMeetingKey = openF1Client.getMeetingKey(lastYear, grandPrix);
        int lastQualiSessionKey = openF1Client.getSessionKey(lastMeetingKey, "Qualifying");
        double lastPoleTime = openF1Client.getFastestLap(lastQualiSessionKey);

        // FP2 loňský
        double lastFP2 = openF1Client.getFastestLapFromSession(lastMeetingKey, "Practice 2");

        // 2️⃣ Letošní rok
        int currentMeetingKey = openF1Client.getMeetingKey(year, grandPrix);
        double currentFP2 = openF1Client.getFastestLapFromSession(currentMeetingKey, "Practice 2");

        // 3️⃣ Predikce
        double predictedPole = lastPoleTime + (currentFP2 - lastFP2);
        String formattedTime = formatLapTime(predictedPole);

        return PoleOutputDTO.builder()
                .poleLapTime(formattedTime)
                .year(year)
                .grandPrix(grandPrix.name())
                .build();
    }

    private String formatLapTime(double lapTime) {
        int minutes = (int) (lapTime / 60);
        double seconds = lapTime % 60;
        return String.format("%d:%06.3f", minutes, seconds);
    }
}
