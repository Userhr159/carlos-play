package com.carlos.carlos_play.persistence.mapper;

import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class StatusMapper {

    @Named("charToBoolean")
    public Boolean charToBoolean(String estado) {
        if (estado == null) return null;
        // D = Disponible (true), cualquier otra cosa = false
        return estado.equalsIgnoreCase("D");
    }

    @Named("booleanToChar")
    public  String booleanToChar(Boolean available) {
        if (available == null) return "N"; // Valor por defecto si es nulo
        return available ? "D" : "N";
    }
}