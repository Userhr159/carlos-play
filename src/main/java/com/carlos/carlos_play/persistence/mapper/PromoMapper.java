package com.carlos.carlos_play.persistence.mapper;

import com.carlos.carlos_play.domain.dto.PromoDto;
import com.carlos.carlos_play.persistence.entity.PromosEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

import java.util.List;

//Mapper de PROMO
@Mapper(componentModel = "spring") // Permite inyectarlo con @Autowired
public interface PromoMapper {

    // Si los nombres de los atributos en el Record y la Entity son iguales,
    // MapStruct hace el trabajo automáticamente.
    PromoDto toDto(PromosEntity promosEntity);

    List<PromoDto> toPromosDto(List<PromosEntity> promosEntities);

    @InheritInverseConfiguration
        // Si quieres que el ID se ignore al crear una nueva promo desde un DTO
        // @Mapping(target = "id", ignore = true)
    PromosEntity toEntity(PromoDto promoDto);
}