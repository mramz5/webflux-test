package org.isoft.webflux.mapper;

import org.isoft.webflux.dto.CustomerDTO;
import org.isoft.webflux.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    Customer toEntity(CustomerDTO request);
    CustomerDTO toDTO(Customer customer);

    List<CustomerDTO> toDTOList(List<Customer> customers);
    List<Customer> toList(List<CustomerDTO> customers);
}
