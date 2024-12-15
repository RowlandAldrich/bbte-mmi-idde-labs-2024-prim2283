package edu.bbte.idde.prim2283.dataaccess.exceptions;

public class UpdateTourException extends RuntimeException {
    public UpdateTourException(String message) {
        super(message);
    }

    public UpdateTourException(String message, Throwable cause) {
        super(message, cause);
    }
}
