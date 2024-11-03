package edu.bbte.idde.prim2283.dataacces.factory;

import edu.bbte.idde.prim2283.dataacces.TourDAO;

public abstract class DAOFactory {

    public static final int memory = 1;
    public static final int jdbc = 2;

    public abstract TourDAO getTourDAO();

    public static DAOFactory getDAOFactory(int factoryType) {
        return switch (factoryType) {
            case memory -> new InMemoryDAOFactory();
            case jdbc -> new JdbcDAOFactory();
            default -> throw new IllegalArgumentException("Invalid factory type");
        };
    }


}
