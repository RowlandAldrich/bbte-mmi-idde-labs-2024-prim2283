package edu.bbte.idde.prim2283.web.indto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParticipantInDTO implements Serializable {

    @NotNull
    private String participantName;

    @NotNull
    @Positive
    private int age;
}
