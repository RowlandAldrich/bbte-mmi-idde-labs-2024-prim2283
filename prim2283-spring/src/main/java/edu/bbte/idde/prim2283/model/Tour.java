package edu.bbte.idde.prim2283.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "tours")
public class Tour extends BaseEntity {
    @Column(name = "name")
    private String name;

    @Column(name = "startPlace")
    private String startPlace;

    @Column(name = "endPlace")
    private String endPlace;

    @Column(name = "startTime")
    private String startTime;

    @Column(name = "price")
    private double price;

    @OneToMany(mappedBy = "tour", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Participant> participants = new ArrayList<>();
}