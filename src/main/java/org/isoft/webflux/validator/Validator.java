package org.isoft.webflux.validator;

import org.isoft.webflux.dto.BaseDTO;
import org.isoft.webflux.exception.BindingException;

public interface Validator<T extends BaseDTO> {

    BindingException validateForCreate(T dto);

    BindingException validateForUpdate(T dto);

    /**
     * @param dto
     * @param opType :  1 is create ,2 is read, 3 is update, 4 is delete
     */
    default void checkForOpCorrectness(T dto, BindingException bindingException, byte opType) {
        switch (opType) {
            case 1:
                if (dto.getId() != null)
                    bindingException.addError("update instead of create");
                break;
            case 3:
                if (dto.getId() == null)
                    bindingException.addError("create instead of update");
                break;
        }
    }
}
