package edu.bbte.idde.prim2283.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tokens")
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "tokenValue")
    private String tokenValue;

    @Column(name = "muveletType")
    private String muveletType;

    @Column(name = "entityName")
    private String entityName;
}

