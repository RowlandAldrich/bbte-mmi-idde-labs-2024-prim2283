package edu.bbte.idde.prim2283.dataacces.factory;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.jdbc.TourDAOJdbcImpl;

public class JdbcDAOFactory extends DAOFactory {

    @Override
    public TourDAO getTourDAO() {
        return new TourDAOJdbcImpl();
    }
}
