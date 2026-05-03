package com.carlos.carlos_play.persistence.crud;

import com.carlos.carlos_play.persistence.entity.PromosEntity;
import org.springframework.data.repository.CrudRepository;
// Crud de PROMO
public interface CrudPromoEntity extends CrudRepository<PromosEntity, Long> {
    PromosEntity findFirsByTitulo (String titulo);
}
