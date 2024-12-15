package edu.bbte.idde.prim2283.web.exceptionhandler;

import lombok.Data;

import java.util.Map;

@Data
public class ValidationErrorResponse {
    private final String message;
    private Map<String, String> fieldErrors;

    ValidationErrorResponse(String message, Map<String, String> fieldErrors) {
        this.message = message;
        this.fieldErrors = fieldErrors;
    }
}
