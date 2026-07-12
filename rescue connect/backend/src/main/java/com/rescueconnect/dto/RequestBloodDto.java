package com.rescueconnect.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestBloodDTO {
    private String bloodGroup;
    private double latitude;
    private double longitude;
    private String userPhone;   // optional
}
