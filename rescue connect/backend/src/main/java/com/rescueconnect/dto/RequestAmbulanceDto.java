package com.rescueconnect.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestAmbulanceDTO {
    private double latitude;
    private double longitude;
    private String userPhone;   // optional for SMS or notification
    private String note;        // optional message
}
