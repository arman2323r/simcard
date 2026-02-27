package org.simcard.mapper;

import org.mapstruct.Mapper;
import org.simcard.dto.CustomerDto;
import org.simcard.model.CustomerEntity;
import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDto(CustomerEntity customerEntity);
    CustomerEntity toEntity(CustomerDto customerDto);
}
