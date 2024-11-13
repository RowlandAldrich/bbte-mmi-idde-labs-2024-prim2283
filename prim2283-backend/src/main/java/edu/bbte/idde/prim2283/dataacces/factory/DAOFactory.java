package edu.bbte.idde.prim2283.dataacces.factory;

import edu.bbte.idde.prim2283.dataacces.TourDAO;

public abstract class DAOFactory {

    private static DAOFactory instance;

    public abstract TourDAO getTourDAO();

    public static synchronized DAOFactory getDAOFactory() {
        if (instance == null) {
            instance = new InMemoryDAOFactory();
        }
        return instance;
    }
}