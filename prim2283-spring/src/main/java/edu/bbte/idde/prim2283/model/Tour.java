package edu.bbte.idde.prim2283.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tour extends BaseEntity {
    private String name;
    private String startPlace;
    private String endPlace;
    private String startTime;
    private double price;


    public Tour(int id, String name, String startPlace, String endPlace, String startTime, double price) {
        super();
        setId(id);
        this.name = name;
        this.startPlace = startPlace;
        this.endPlace = endPlace;
        this.startTime = startTime;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Tour{"
                +
                "id=" + getId()
                +
                ", name='" + name + '\''
                +
                ", startPlace='" + startPlace + '\''
                +
                ", endPlace='" + endPlace + '\''
                +
                ", startTime='" + startTime + '\''
                +
                ", price=" + price
                +
                '}';
    }
}