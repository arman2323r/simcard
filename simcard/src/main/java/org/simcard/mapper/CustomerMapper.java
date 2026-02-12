package org.simcard.mapper;

import org.mapstruct.Mapper;
import org.simcard.dto.CustomerDto;
import org.simcard.model.CustomerEntity;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDto(CustomerEntity customerEntity);
    CustomerEntity toEntity(CustomerDto customerDto);
}
