package com.example.f1_predictor.client.openf1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class MeetingDTO {

    @JsonProperty("meeting_key")
    private int meetingKey;

    @JsonProperty("meeting_name")
    private String meetingName;

    @JsonProperty("year")
    private int year;
}
