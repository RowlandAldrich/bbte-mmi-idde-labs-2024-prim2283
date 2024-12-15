package edu.bbte.idde.prim2283.web.exceptionhandler;

import lombok.Data;

@Data
public class ErrorResponse {
    private final String message;

    ErrorResponse(String message) {
        this.message = message;
    }
}
