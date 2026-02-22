package com.example.f1_predictor.client.openf1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class SessionDTO {

    @JsonProperty("session_key")
    private int sessionKey;

    @JsonProperty("session_name")
    private String sessionName;

    @JsonProperty("meeting_key")
    private int meetingKey;
}
