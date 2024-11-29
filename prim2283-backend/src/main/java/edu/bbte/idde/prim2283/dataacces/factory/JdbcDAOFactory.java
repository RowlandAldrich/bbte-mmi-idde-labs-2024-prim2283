package edu.bbte.idde.prim2283.dataacces.factory;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.jdbc.TourDAOJdbcImpl;

import java.util.concurrent.locks.ReentrantLock;

public class JdbcDAOFactory extends DAOFactory {

    private static TourDAO tourDAOjdbcInstance;
    private static final ReentrantLock lock = new ReentrantLock();

    @Override
    public TourDAO getTourDAO() {
        if (tourDAOjdbcInstance == null) {
            lock.lock();
            try {
                if (tourDAOjdbcInstance == null) {
                    tourDAOjdbcInstance = new TourDAOJdbcImpl();
                }
            } finally {
                lock.unlock();
            }
        }
        return tourDAOjdbcInstance;
    }
}