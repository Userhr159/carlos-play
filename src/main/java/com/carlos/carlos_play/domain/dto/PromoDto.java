package com.carlos.carlos_play.domain.dto;

import java.time.LocalDate;

// DTO DE PROMO
public record PromoDto(
        Long id,
        String titulo,
        String descripcion,
        String img,
        String basesCondiciones,
        LocalDate validoDesde,
        LocalDate validoHasta
) {
    // Los records ya traen internamente:
    // - Constructor
    // - Getters (se llaman como el campo: dto.titulo())
    // - equals, hashCode y toString
}