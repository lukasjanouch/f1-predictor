package com.example.f1_predictor.enums;

import lombok.Getter;

@Getter
public enum GrandPrix {

    AUSTRALIA("Australian Grand Prix"),
    CHINA("Chinese Grand Prix"),
    JAPAN("Japanese Grand Prix"),
    BAHRAIN("Bahrain Grand Prix"),
    SAUDI_ARABIA("Saudi Arabian Grand Prix"),
    MIAMI("Miami Grand Prix"),
    CANADA("Canadian Grand Prix"),
    MONACO("Monaco Grand Prix"),
    SPAIN_BARCELONA("Barcelona‑Catalunya Grand Prix"),
    AUSTRIA("Austrian Grand Prix"),
    GREAT_BRITAIN("British Grand Prix"),
    BELGIUM("Belgian Grand Prix"),
    HUNGARY("Hungarian Grand Prix"),
    NETHERLANDS("Dutch Grand Prix"),
    ITALY("Italian Grand Prix"),
    SPAIN_MADRID("Spanish Grand Prix"),
    AZERBAIJAN("Azerbaijan Grand Prix"),
    SINGAPORE("Singapore Grand Prix"),
    USA_AUSTIN("United States Grand Prix"),
    MEXICO("Mexico City Grand Prix"),
    BRAZIL("Brazilian Grand Prix"),
    USA_LAS_VEGAS("Las Vegas Grand Prix"),
    QATAR("Qatar Grand Prix"),
    ABU_DHABI("Abu Dhabi Grand Prix");

    private final String meetingName;

    GrandPrix(String meetingName) {
        this.meetingName = meetingName;
    }

}
