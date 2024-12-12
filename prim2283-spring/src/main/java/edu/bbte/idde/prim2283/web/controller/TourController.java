package edu.bbte.idde.prim2283.web.controller;

import edu.bbte.idde.prim2283.service.TourService;
import edu.bbte.idde.prim2283.web.dto.TourDTO;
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
    public List<TourDTO> getAllTours() {
        return tourMapper.modelsToDTO(tourService.getAllTours());
    }

    @GetMapping("/{id}")
    public TourDTO getTourById(@PathVariable int id) {
        return tourMapper.toDto(tourService.getTourById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TourDTO createTour(@RequestBody @Valid TourDTO tourDTO) {
        var tour = tourMapper.toModel(tourDTO);
        tourService.createTour(tour);
        return tourMapper.toDto(tour);
    }

    @PutMapping("/{id}")
    public TourDTO updateTour(@PathVariable int id, @RequestBody @Valid TourDTO tourDTO) {
        var tour = tourMapper.toModel(tourDTO);
        tour.setId(id);
        tourService.updateTour(tour);
        return tourMapper.toDto(tour);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTour(@PathVariable int id) {
        tourService.deleteTour(id);
    }

    /*
    @GetMapping("/search")
    public List<TourDTO> searchTour(@RequestParam String query) {
        return tourMapper.modelsToDTO(tourService.searchTours(query));
    } */
}
