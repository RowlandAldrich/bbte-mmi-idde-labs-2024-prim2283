package edu.bbte.idde.prim2283.service.exceptions;

public class TourNotFoundException extends RuntimeException {

    public TourNotFoundException(String message) {
        super(message);
    }

    public TourNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
