package com.example.f1_predictor.client.openf1;

import com.example.f1_predictor.client.openf1.dto.LapDTO;
import com.example.f1_predictor.client.openf1.dto.MeetingDTO;
import com.example.f1_predictor.client.openf1.dto.SessionDTO;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.f1_predictor.enums.GrandPrix;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class OpenF1Client {

    private final WebClient openF1WebClient;

    public int getMeetingKey(int year, GrandPrix gp) {

        MeetingDTO[] meetings = openF1WebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/meetings")
                        .queryParam("year", year)
                        .queryParam("meeting_name", gp.getMeetingName())
                        .build())
                .retrieve()
                .bodyToMono(MeetingDTO[].class)
                .block();

        if (meetings == null || meetings.length == 0) {
            throw new RuntimeException("Meeting not found");
        }

        return meetings[0].getMeetingKey();
    }

    public int getSessionKey(int meetingKey, String sessionName) {

        SessionDTO[] sessions = openF1WebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/sessions")
                        .queryParam("meeting_key", meetingKey)
                        .build())
                .retrieve()
                .bodyToMono(SessionDTO[].class)
                .block();

        return Arrays.stream(sessions)
                .filter(s -> s.getSessionName().equalsIgnoreCase(sessionName))
                .findFirst()
                .orElseThrow()
                .getSessionKey();
    }

    public List<LapDTO> getLaps(int sessionKey) {

        LapDTO[] laps = openF1WebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/laps")
                        .queryParam("session_key", sessionKey)
                        .build())
                .retrieve()
                .bodyToMono(LapDTO[].class)
                .block();

        return Arrays.asList(laps);
    }

    public double getFastestLap(int sessionKey) {

        return getLaps(sessionKey).stream()
                .filter(l -> l.getLapDuration() != null)
                .filter(l -> !l.isPitOutLap())
                .mapToDouble(LapDTO::getLapDuration)
                .min()
                .orElseThrow();
    }

    public double getFastestLapFromSession(int meetingKey, String sessionName) {
        int sessionKey = getSessionKey(meetingKey, sessionName);
        return getFastestLap(sessionKey);
    }
}
