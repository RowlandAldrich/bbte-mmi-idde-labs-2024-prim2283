package edu.bbte.idde.prim2283.web.outdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParticipantOutDTO implements Serializable {

    private int id;
    private String participantName;
    private int age;
}
