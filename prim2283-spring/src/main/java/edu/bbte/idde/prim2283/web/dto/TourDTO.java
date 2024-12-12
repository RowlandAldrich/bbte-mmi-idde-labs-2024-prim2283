package edu.bbte.idde.prim2283.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class TourDTO {

    private int id;

    @NotBlank
    private String name;

    @NotBlank
    private String startPlace;

    @NotBlank
    private String endPlace;

    @NotBlank
    private String startTime;

    @Positive
    private double price;
}
