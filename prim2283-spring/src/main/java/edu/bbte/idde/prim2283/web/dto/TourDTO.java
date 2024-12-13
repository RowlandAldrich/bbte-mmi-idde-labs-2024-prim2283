package edu.bbte.idde.prim2283.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TourDTO implements Serializable {
    
    @NotNull
    private String name;

    @NotNull
    private String startPlace;

    @NotNull
    private String endPlace;

    @NotNull
    private String startTime;

    @Positive
    private double price;
}
