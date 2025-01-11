package edu.bbte.idde.prim2283.web.controller;

import edu.bbte.idde.prim2283.service.TourService;
import edu.bbte.idde.prim2283.web.indto.ParticipantInDTO;
import edu.bbte.idde.prim2283.web.indto.TourInDTO;
import edu.bbte.idde.prim2283.web.mapper.ParticipantMapper;
import edu.bbte.idde.prim2283.web.outdto.ParticipantOutDTO;
import edu.bbte.idde.prim2283.web.outdto.TourOutDTO;
import edu.bbte.idde.prim2283.web.mapper.TourMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
public class TourController {

    private final TourService tourService;
    private final TourMapper tourMapper;
    private final ParticipantMapper participantMapper;

    public TourController(TourService tourService, TourMapper tourMapper, ParticipantMapper participantMapper) {
        this.tourService = tourService;
        this.tourMapper = tourMapper;
        this.participantMapper = participantMapper;
    }

    @GetMapping
    public List<TourOutDTO> getAllTours(@RequestParam(required = false) String name) {
        if (name != null && !name.isEmpty()) {
            return tourMapper.modelsToDTO(tourService.searchByName(name));
        }
        return tourMapper.modelsToDTO(tourService.getAllTours());
    }

    @GetMapping("/{id}")
    public TourOutDTO getTourById(@PathVariable int id) {
        return tourMapper.toDto(tourService.getTourById(id));
    }

    @GetMapping("/{tourId}/participants")
    public List<ParticipantOutDTO> getParticipants(@PathVariable int tourId) {
        var participants = tourService.getParticipantsByTourId(tourId);
        return participantMapper.modelsToDTO(participants);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TourOutDTO createTour(@RequestBody @Valid TourInDTO tourInDTO) {
        var tour = tourMapper.toModel(tourInDTO);
        tourService.createTour(tour);
        return tourMapper.toDto(tour);
    }

    @PostMapping("/{tourId}/participants")
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipantOutDTO addParticipant(@PathVariable int tourId,
                                            @RequestBody @Valid ParticipantInDTO participantInDTO) {
        var participant = participantMapper.toModel(participantInDTO);
        var addedParticipant = tourService.addParticipantToTour(tourId, participant);
        return participantMapper.toDto(addedParticipant);
    }

    @PutMapping("/{id}")
    public TourOutDTO updateTour(@PathVariable int id, @RequestBody @Valid TourInDTO tourInDTO) {
        var tour = tourMapper.toModel(tourInDTO);
        tour.setId(id);
        tourService.updateTour(tour);
        return tourMapper.toDto(tour);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTour(@PathVariable int id) {
        tourService.deleteTour(id);
    }

    @DeleteMapping("/{tourId}/participants/{participantId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteParticipant(@PathVariable int tourId, @PathVariable int participantId) {
        tourService.removeParticipantFromTour(tourId, participantId);
    }
}
