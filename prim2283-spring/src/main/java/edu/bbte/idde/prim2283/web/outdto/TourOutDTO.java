package edu.bbte.idde.prim2283.web.outdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TourOutDTO implements Serializable {

    private int id;
    private String name;
    private String startPlace;
    private String endPlace;
    private String startTime;
    private double price;
}
