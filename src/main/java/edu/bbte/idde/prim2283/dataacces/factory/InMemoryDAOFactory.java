package edu.bbte.idde.prim2283.dataacces.factory;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.TourDAOImpl;

public class InMemoryDAOFactory extends DAOFactory {

    @Override
    public TourDAO getTourDAO() {
        return new TourDAOImpl();
    }
}
