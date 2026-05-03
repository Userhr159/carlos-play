package com.carlos.carlos_play.persistence;

import com.carlos.carlos_play.domain.dto.PromoDto;
import com.carlos.carlos_play.domain.repository.PromoRepository;
import com.carlos.carlos_play.persistence.crud.CrudPromoEntity;
import com.carlos.carlos_play.persistence.entity.PromosEntity;
import com.carlos.carlos_play.persistence.mapper.PromoMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PromoEntityRepository implements PromoRepository {

    private final CrudPromoEntity crudPromoEntity; // El Crud de Spring Data JPA
    private final PromoMapper mapper;              // El que convierte Entity <-> DTO (o Dominio)

    // Inyectamos solo el CRUD y el MAPPER
    public PromoEntityRepository(CrudPromoEntity crudPromoEntity, PromoMapper mapper) {
        this.crudPromoEntity = crudPromoEntity;
        this.mapper = mapper;
    }

    @Override
    public List<PromoDto> getAll() {
        // 1. Obtenemos las entidades de la DB
        List<PromosEntity> entities = (List<PromosEntity>) crudPromoEntity.findAll();

        // 2. Usamos el mapper para devolver DTOs (o idealmente Objetos de Dominio)
        return mapper.toPromosDto(entities);
    }
}