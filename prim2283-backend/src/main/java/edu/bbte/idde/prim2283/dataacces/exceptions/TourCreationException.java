package edu.bbte.idde.prim2283.dataacces.exceptions;

public class TourCreationException extends RuntimeException {

    public TourCreationException(String message) {
        super(message);
    }

    public TourCreationException(String message, Throwable cause) {
        super(message, cause);
    }
}
