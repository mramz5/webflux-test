package org.isoft.webflux.validator;

import org.isoft.webflux.dto.ProductDTO;
import org.isoft.webflux.exception.BindingException;
import org.springframework.stereotype.Component;

@Component
public class ProductValidator implements Validator<ProductDTO> {

    public BindingException validateForCreate(ProductDTO dto) {
        BindingException bindingException = new BindingException(ProductDTO.class);
        if (dto != null) {
            checkForOpCorrectness(dto, bindingException, (byte) 1);
        }
        return bindingException;
    }

    @Override
    public BindingException validateForUpdate(ProductDTO dto) {
        BindingException bindingException = new BindingException(ProductDTO.class);
        if (dto != null) {
            checkForOpCorrectness(dto, bindingException, (byte) 3);
        }
        return bindingException;
    }
}
