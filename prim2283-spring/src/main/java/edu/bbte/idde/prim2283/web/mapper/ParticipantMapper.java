package edu.bbte.idde.prim2283.web.mapper;

import edu.bbte.idde.prim2283.model.Participant;
import edu.bbte.idde.prim2283.web.indto.ParticipantInDTO;
import edu.bbte.idde.prim2283.web.outdto.ParticipantOutDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class ParticipantMapper {

    public abstract ParticipantOutDTO toDto(Participant participant);

    @Mapping(target = "id", ignore = true)
    public abstract Participant toModel(ParticipantInDTO participantInDTO);

    @Mapping(target = "id", ignore = true)
    public abstract List<ParticipantOutDTO> modelsToDTO(List<Participant> participants);

    public abstract List<Participant> dtosToModels(List<ParticipantInDTO> participantsInDTOs);
}
