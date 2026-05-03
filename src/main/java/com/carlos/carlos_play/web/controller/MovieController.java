package com.carlos.carlos_play.web.controller;


import com.carlos.carlos_play.domain.dto.MovieDto;
import com.carlos.carlos_play.domain.dto.SuggestRequestDto;
import com.carlos.carlos_play.domain.dto.UpdateMovieDto;
import com.carlos.carlos_play.domain.repository.MovieRepository;
import com.carlos.carlos_play.domain.service.MovieService;
import com.carlos.carlos_play.domain.service.PlaziPlayAiService;
import com.carlos.carlos_play.persistence.entity.MovieEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operations about movies of PlatziPlay")
public class MovieController {

   private final MovieService movieService;
   private final PlaziPlayAiService aiService;

    public MovieController(MovieService movieService, PlaziPlayAiService plaziPlayAiService, PlaziPlayAiService aiService) {
        this.movieService = movieService;
        this.aiService = aiService;
    }


    @GetMapping
    public ResponseEntity<List<MovieDto>>getAllMovies (){
        return ResponseEntity.ok(this.movieService.getAllMovies());
    }


    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener una peli por su identificador",
            description = "Retorna ña peli que coincida con el identificador enviado",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Pelicula encontrada"),
                    @ApiResponse(responseCode = "404", description = "pelicula no encontrada", content = @Content)
            }
    )
    public ResponseEntity<MovieDto> getById(@Parameter(description = "Identificador de la pelicula recuperar", example = "9") @PathVariable long id){

        MovieDto movieDto =this.movieService.getById(id);

        if (movieDto == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movieDto);

    }

    @PostMapping("/suggest")
    public ResponseEntity<String> generateMoviesSuggestion(@RequestBody SuggestRequestDto suggestRequestDto){
        return ResponseEntity.ok(this.aiService.generateMoviesSuggestion(suggestRequestDto.userPreferences()));
    }



    @PostMapping
    public ResponseEntity<MovieDto> add(@RequestBody MovieDto movieDto){
        MovieDto movieDtoResponse = this.movieService.add(movieDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(movieDtoResponse);

    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> update(@PathVariable long id,@RequestBody @Valid UpdateMovieDto UpdateMovieDto){
        return ResponseEntity.ok(this.movieService.update(id, UpdateMovieDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable long id){
        this.movieService.delete(id);
        return ResponseEntity.ok().build();
    }



}
