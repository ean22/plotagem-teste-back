package com.example.demo.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CoordenadaDTO {
    private double lat;
    private double lng;

    @Override
    public String toString() {
        return "{" +
            "lat=" + lat +
            ", lng=" + lng +
            '}';
    }
}

