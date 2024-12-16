package edu.bbte.idde.prim2283.web.mapper;

import edu.bbte.idde.prim2283.model.Tour;
import edu.bbte.idde.prim2283.web.indto.TourInDTO;
import edu.bbte.idde.prim2283.web.outdto.TourOutDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class TourMapper {

    public abstract TourOutDTO toDto(Tour tour);
    
    @Mapping(target = "id", ignore = true)
    public abstract Tour toModel(TourInDTO tourInDTO);

    @Mapping(target = "id", ignore = true)
    public abstract List<TourOutDTO> modelsToDTO(List<Tour> tours);

    public abstract List<Tour> dtosToModels(List<TourInDTO> tourInDTOs);
}
