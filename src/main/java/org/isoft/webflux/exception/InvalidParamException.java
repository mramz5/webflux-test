package org.isoft.webflux.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.isoft.webflux.config.Constants.INVALID_PARAM_MESSAGE;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidParamException extends RuntimeException {
    public InvalidParamException(Object param) {
        super(INVALID_PARAM_MESSAGE + param);
    }
}
