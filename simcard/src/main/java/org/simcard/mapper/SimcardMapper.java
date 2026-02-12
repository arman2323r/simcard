package org.simcard.mapper;

import org.mapstruct.Mapper;
import org.simcard.dto.SimcardDto;
import org.simcard.model.SimcardEntity;

@Mapper(componentModel = "spring")
public interface SimcardMapper {
        SimcardDto toDto(SimcardEntity simcardEntity);
        SimcardEntity toEntity(SimcardDto simcardDto);
}
