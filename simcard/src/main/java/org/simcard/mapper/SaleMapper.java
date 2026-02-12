package org.simcard.mapper;

import org.mapstruct.Mapper;
import org.simcard.dto.SaleDto;
import org.simcard.dto.SimcardDto;
import org.simcard.model.SaleEntity;
import org.simcard.model.SimcardEntity;

@Mapper(componentModel = "spring")
public interface SaleMapper {
    SaleDto toDto(SaleEntity saleEntity);
    SaleEntity toEntity(SaleDto saleDto);
}
