package edu.bbte.idde.prim2283.dataacces.factory;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.util.PropertyProvider;

import java.util.Objects;

public abstract class DAOFactory {

    private static DAOFactory instance;

    public abstract TourDAO getTourDAO();

    public static synchronized DAOFactory getDAOFactory() {
        if (instance == null) {
            String daoType = PropertyProvider.getProperty("db.type");
            if (Objects.equals(daoType, "jdbc")) {
                instance = new JdbcDAOFactory();
            } else {
                instance = new InMemoryDAOFactory();
            }
        }
        return instance;
    }
}