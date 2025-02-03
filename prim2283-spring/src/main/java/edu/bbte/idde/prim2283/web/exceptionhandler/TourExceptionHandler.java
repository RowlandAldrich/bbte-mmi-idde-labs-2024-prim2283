package edu.bbte.idde.prim2283.web.exceptionhandler;

import edu.bbte.idde.prim2283.dataaccess.exceptions.MissingTokenException;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.dataaccess.exceptions.TourRetrievalException;
import edu.bbte.idde.prim2283.web.outdto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class TourExceptionHandler {

    @ExceptionHandler(TourNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleTourNotFoundException(TourNotFoundException e) {
        return new ErrorResponse(e.getMessage());
    }

    @ExceptionHandler(TourCreationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleTourCreationException(TourCreationException e) {
        return new ErrorResponse(e.getMessage());
    }

    @ExceptionHandler(TourRetrievalException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleTourRetrievalException(TourRetrievalException e) {
        return new ErrorResponse(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleGenericException(Exception e) {
        return new ErrorResponse(e.getMessage());
    }


    @ExceptionHandler(MissingTokenException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleMissingTokenException(MissingTokenException e) {
        return new ErrorResponse(e.getMessage());
    }
}