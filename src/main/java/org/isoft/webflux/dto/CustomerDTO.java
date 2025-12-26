package org.isoft.webflux.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTO implements BaseDTO {
    @Positive
    private Integer id;
    @Pattern(regexp = "^[a-zA-Z]+$", message = "invalid name")
    private String name;
    @Email(message = "invalid email")
    private String email;

    public CustomerDTO(String name, String email) {
        this(null, name, email);
    }

    public static CustomerDTO getInvalidCustomerDto() {
        return new CustomerDTO(-1, "", "");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        CustomerDTO that = (CustomerDTO) o;
        return getName().equals(that.getName()) && getEmail().equals(that.getEmail());
    }

    @Override
    public int hashCode() {
        int result = getName().hashCode();
        result = 31 * result + getEmail().hashCode();
        return result;
    }
}