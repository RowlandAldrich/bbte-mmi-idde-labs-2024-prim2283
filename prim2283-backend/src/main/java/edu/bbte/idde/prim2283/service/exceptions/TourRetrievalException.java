package edu.bbte.idde.prim2283.service.exceptions;

public class TourRetrievalException extends RuntimeException {

    public TourRetrievalException(String message) {
        super(message);
    }

    public TourRetrievalException(String message, Throwable cause) {
        super(message, cause);
    }
}
