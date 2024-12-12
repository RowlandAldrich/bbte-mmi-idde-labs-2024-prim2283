package edu.bbte.idde.prim2283.web.mapper;

import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.web.dto.TourDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class TourMapper {

    public abstract TourDTO toDto(Tour tour);
    public abstract Tour toModel(TourDTO tourDTO);
    public abstract List<TourDTO> modelsToDTO(List<Tour> models);
    public abstract List<Tour> dtosToModels(List<TourDTO> dtos);
}
