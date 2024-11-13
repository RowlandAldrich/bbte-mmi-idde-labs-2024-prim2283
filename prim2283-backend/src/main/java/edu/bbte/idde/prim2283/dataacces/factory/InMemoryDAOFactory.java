package edu.bbte.idde.prim2283.dataacces.factory;

import edu.bbte.idde.prim2283.dataacces.TourDAO;
import edu.bbte.idde.prim2283.dataacces.TourDAOImpl;

import java.util.concurrent.locks.ReentrantLock;

public class InMemoryDAOFactory extends DAOFactory {

    private static volatile TourDAO tourDAOInMemoryInstance;
    private static final ReentrantLock lock = new ReentrantLock();

    @Override
    public TourDAO getTourDAO() {
        if (tourDAOInMemoryInstance == null) {
            lock.lock();
            try {
                if (tourDAOInMemoryInstance == null) {
                    tourDAOInMemoryInstance = new TourDAOImpl();
                }
            } finally {
                lock.unlock();
            }
        }
        return tourDAOInMemoryInstance;
    }
}
