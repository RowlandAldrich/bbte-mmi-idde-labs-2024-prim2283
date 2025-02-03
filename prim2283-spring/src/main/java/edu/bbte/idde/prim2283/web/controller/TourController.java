package edu.bbte.idde.prim2283.web.controller;

import edu.bbte.idde.prim2283.dataaccess.exceptions.MissingTokenException;
import edu.bbte.idde.prim2283.service.TourService;
import edu.bbte.idde.prim2283.web.indto.TourInDTO;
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

    public TourController(TourService tourService, TourMapper tourMapper) {
        this.tourService = tourService;
        this.tourMapper = tourMapper;
    }

    @GetMapping
    public List<TourOutDTO> getAllTours(@RequestParam(required = false) String name, @RequestHeader String token) {

        if (token == null) {
            return (List<TourOutDTO>) new MissingTokenException("Missing token!");
        }

        if (name != null && !name.isEmpty()) {
            return tourMapper.modelsToDTO(tourService.searchByName(name));
        }
        return tourMapper.modelsToDTO(tourService.getAllTours());
    }

    @GetMapping("/{id}")
    public TourOutDTO getTourById(@PathVariable int id) {
        return tourMapper.toDto(tourService.getTourById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TourOutDTO createTour(@RequestBody @Valid TourInDTO tourInDTO) {
        var tour = tourMapper.toModel(tourInDTO);
        tourService.createTour(tour);
        return tourMapper.toDto(tour);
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
}
