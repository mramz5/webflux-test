package org.isoft.webflux.validator;

import org.isoft.webflux.dto.CustomerDTO;
import org.isoft.webflux.exception.BindingException;
import org.springframework.stereotype.Component;

@Component
public class CustomerValidator implements Validator<CustomerDTO> {

    public BindingException validateForCreate(CustomerDTO dto) {
        BindingException bindingException = new BindingException(CustomerDTO.class);
        if (dto != null) {
            checkForOpCorrectness(dto, bindingException, (byte) 1);
        }
        return bindingException;
    }

    @Override
    public BindingException validateForUpdate(CustomerDTO dto) {
        BindingException bindingException = new BindingException(CustomerDTO.class);
        if (dto != null) {
            checkForOpCorrectness(dto, bindingException, (byte) 3);
        }
        return bindingException;
    }
}
