package edu.bbte.idde.prim2283.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Tour extends BaseEntity {
    private String name;
    private String startPlace;
    private String endPlace;
    private String startTime;
    private double price;
    private Timestamp lastUpdatedAt;

    public Tour(int id, String name, String startPlace, String endPlace, String startTime, double price, Timestamp lastUpdatedAt) {
        super();
        setId(id);
        this.name = name;
        this.startPlace = startPlace;
        this.endPlace = endPlace;
        this.startTime = startTime;
        this.price = price;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public Tour(String name, String startPlace, String endPlace, String startTime, double price, Timestamp lastUpdatedAt) {
        super();
        this.name = name;
        this.startPlace = startPlace;
        this.endPlace = endPlace;
        this.startTime = startTime;
        this.price = price;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public Tour() {
        super();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStartPlace() {
        return startPlace;
    }

    public void setStartPlace(String startPlace) {
        this.startPlace = startPlace;
    }

    public String getEndPlace() {
        return endPlace;
    }

    public void setEndPlace(String endPlace) {
        this.endPlace = endPlace;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Timestamp getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(Timestamp lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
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