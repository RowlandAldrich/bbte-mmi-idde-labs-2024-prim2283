package edu.bbte.idde.prim2283.dataaccess.exceptions;

public class DeleteTourException extends RuntimeException {
    public DeleteTourException(String message) {
        super(message);
    }

    public DeleteTourException(String message, Throwable cause) {
        super(message, cause);
    }
}
