package edu.bbte.idde.prim2283.web.exceptionhandler;

import edu.bbte.idde.prim2283.service.exceptions.TourCreationException;
import edu.bbte.idde.prim2283.service.exceptions.TourNotFoundException;
import edu.bbte.idde.prim2283.service.exceptions.TourRetrievalException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TourExceptionHandler {

    @ExceptionHandler(TourNotFoundException.class)
    public ResponseEntity<String> handleTourNotFoundException(TourNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(TourCreationException.class)
    public ResponseEntity<String> handleTourCreationException(TourCreationException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }

    @ExceptionHandler(TourRetrievalException.class)
    public ResponseEntity<String> handleTourRetrievalException(TourRetrievalException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error occurred: " + e.getMessage());
    }
}
