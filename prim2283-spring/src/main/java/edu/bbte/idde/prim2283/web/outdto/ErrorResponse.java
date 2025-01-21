package edu.bbte.idde.prim2283.web.outdto;

import lombok.Data;

@Data
public class ErrorResponse {
    private final String message;

    public ErrorResponse(String message) {
        this.message = message;
    }
}
