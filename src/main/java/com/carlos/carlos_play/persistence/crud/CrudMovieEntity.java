package com.carlos.carlos_play.persistence.crud;

import com.carlos.carlos_play.persistence.entity.MovieEntity;
import org.springframework.data.repository.CrudRepository;

public interface CrudMovieEntity  extends CrudRepository <MovieEntity, Long> {
    MovieEntity findFirsByTitulo (String titulo);

}
