package edu.bbte.idde.prim2283.dataacces.exceptions;

public class CreateTableException extends RuntimeException {

    public CreateTableException(String message) {
        super(message);
    }

    public CreateTableException(String message, Throwable cause) {
        super(message, cause);
    }
}
