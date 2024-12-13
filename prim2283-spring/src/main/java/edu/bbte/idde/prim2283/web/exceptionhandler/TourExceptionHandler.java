package edu.bbte.idde.prim2283.web.exceptionhandler;


import edu.bbte.idde.prim2283.web.exception.TourCreationException;
import edu.bbte.idde.prim2283.web.exception.TourNotFoundException;
import edu.bbte.idde.prim2283.web.exception.TourRetrievalException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TourExceptionHandler {

    @ExceptionHandler(TourNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleTourNotFoundException(TourNotFoundException e) {
        return e.getMessage();
    }

    @ExceptionHandler(TourCreationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleTourCreationException(TourCreationException e) {
        return e.getMessage();
    }

    @ExceptionHandler(TourRetrievalException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleTourRetrievalException(TourRetrievalException e) {
        return e.getMessage();
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleGeneralException(Exception e) {
        return "An unexpected error has occurred." + e.getMessage();
    }
}
