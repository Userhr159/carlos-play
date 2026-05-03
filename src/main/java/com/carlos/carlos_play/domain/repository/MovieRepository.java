package com.carlos.carlos_play.domain.repository;

import com.carlos.carlos_play.domain.dto.MovieDto;
import com.carlos.carlos_play.domain.dto.UpdateMovieDto;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository {
    List<MovieDto> getAll();
    MovieDto getById(long id);
    MovieDto save (MovieDto movieDto);
    MovieDto update(long id, UpdateMovieDto movieDto);
    void delete(long id);

}
