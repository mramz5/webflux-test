package org.isoft.webflux.mapper;

import org.isoft.webflux.dto.CustomerDTO;
import org.isoft.webflux.dto.CustomerOrderDTO;
import org.isoft.webflux.entity.Customer;
import org.isoft.webflux.entity.CustomerOrder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerOrderMapper {

    CustomerOrderMapper INSTANCE = Mappers.getMapper(CustomerOrderMapper.class);

    CustomerOrder toEntity(CustomerOrderDTO request);
    CustomerOrderDTO toDTO(CustomerOrder customer);

    List<CustomerOrderDTO> toDTOList(List<CustomerOrder> customers);
    List<CustomerOrder> toList(List<CustomerOrderDTO> customers);
}
