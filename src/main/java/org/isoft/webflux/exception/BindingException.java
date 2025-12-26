package org.isoft.webflux.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.ArrayList;
import java.util.List;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BindingException extends RuntimeException {
    private final List<String> errorMessages = new ArrayList<>();
    private final String beanName;

    public BindingException(Class<?> beanClass) {
        this.beanName = beanClass.getName();
    }

    public void addError(String error) {
        this.errorMessages.add(error);
    }

    public boolean hasError() {
        return !errorMessages.isEmpty();
    }

    @Override
    public String getMessage() {
        if (errorMessages.isEmpty())
            return "";
        final StringBuilder sb = new StringBuilder(String.format("constraints violated for bean %s : [%s", beanName, errorMessages.getFirst()));
        for (int i = 1; i < errorMessages.size(); i++) {
            sb.append(",").append(errorMessages.get(i));
        }
        if (!errorMessages.isEmpty()) {
            sb.append("]");
        }
        return sb.toString();
    }
}
