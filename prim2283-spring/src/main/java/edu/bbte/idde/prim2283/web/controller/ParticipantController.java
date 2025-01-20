package edu.bbte.idde.prim2283.web.controller;

import edu.bbte.idde.prim2283.service.TourService;
import edu.bbte.idde.prim2283.web.indto.ParticipantInDTO;
import edu.bbte.idde.prim2283.web.mapper.ParticipantMapper;
import edu.bbte.idde.prim2283.web.outdto.ParticipantOutDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tours/{tourId}/participants")
public class ParticipantController {

    private final TourService tourService;
    private final ParticipantMapper participantMapper;

    public ParticipantController(TourService tourService, ParticipantMapper participantMapper) {
        this.tourService = tourService;
        this.participantMapper = participantMapper;
    }

    @GetMapping
    public List<ParticipantOutDTO> getParticipants(@PathVariable int tourId) {
        var participants = tourService.getParticipantsByTourId(tourId);
        return participantMapper.modelsToDTO(participants);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipantOutDTO addParticipant(@PathVariable int tourId,
                                            @RequestBody @Valid ParticipantInDTO participantInDTO) {
        var participant = participantMapper.toModel(participantInDTO);
        var addedParticipant = tourService.addParticipantToTour(tourId, participant);
        return participantMapper.toDto(addedParticipant);
    }

    @DeleteMapping("/{participantId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteParticipant(@PathVariable int tourId, @PathVariable int participantId) {
        tourService.removeParticipantFromTour(tourId, participantId);
    }
}
