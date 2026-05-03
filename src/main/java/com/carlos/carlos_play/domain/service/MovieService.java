package com.carlos.carlos_play.domain.service;


import com.carlos.carlos_play.domain.dto.MovieDto;
import com.carlos.carlos_play.domain.dto.UpdateMovieDto;
import com.carlos.carlos_play.domain.repository.MovieRepository;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;


    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }


    @Tool("Busca todaS las peliculas que existan dentro de la plataforma")
    public List<MovieDto> getAllMovies(){
        return this.movieRepository.getAll();
    }

    public MovieDto getById(long id){
    return this.movieRepository.getById(id);
    }

    public MovieDto add(MovieDto movieDto)
    {
        return this.movieRepository.save(movieDto);
    }
    public MovieDto update(long id, UpdateMovieDto updateMovieDto){
        return this.movieRepository.update(id, updateMovieDto);
    }

    public void delete(long id){
        this.movieRepository.delete(id);
    }
}
