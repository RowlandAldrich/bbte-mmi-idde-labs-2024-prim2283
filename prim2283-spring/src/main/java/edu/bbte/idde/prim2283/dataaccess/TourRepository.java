package edu.bbte.idde.prim2283.dataaccess;

import edu.bbte.idde.prim2283.model.Tour;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TourRepository extends JpaRepository<Tour, Integer> {
    List<Tour> findByName(String name);
}
