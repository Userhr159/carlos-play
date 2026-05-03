package com.carlos.carlos_play.persistence.mapper;


import com.carlos.carlos_play.domain.dto.MovieDto;
import com.carlos.carlos_play.domain.dto.UpdateMovieDto;
import com.carlos.carlos_play.persistence.entity.MovieEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {GenreMapper.class, StatusMapper.class})
public interface MovieMapper {

    // 1. De Entidad a DTO (Funciona bien)
    @Mapping(source = "titulo", target = "title")
    @Mapping(source = "duracion", target = "duration")
    @Mapping(source = "genero", target = "genre", qualifiedByName = "stringToGenre")
    @Mapping(source = "fechaEstreno", target = "releaseDate")
    @Mapping(source = "clasificacion", target = "rating")
    @Mapping(source = "estado", target = "available", qualifiedByName = "charToBoolean")
    MovieDto toDto(MovieEntity entity);

    List<MovieDto> toDto(Iterable<MovieEntity> entities);

    // 2. De DTO a Entidad (Aquí estaba el problema)
    @InheritInverseConfiguration
    // MapStruct necesita que le confirmes explícitamente estas dos conversiones
    // porque los nombres de los métodos @Named no son automáticos.
    @Mapping(source = "genre", target = "genero", qualifiedByName = "genreToString")
    @Mapping(source = "available", target = "estado", qualifiedByName = "booleanToChar")
    MovieEntity toEntity(MovieDto dto);

    // 3. Update (Para quitar el Warning)
    @Mapping(target = "titulo", source = "title")
    @Mapping(target = "fechaEstreno", source = "releaseDate")
    @Mapping(target = "clasificacion", source = "rating")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "duracion", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "genero", ignore = true)
    void updateEntityFromDto(UpdateMovieDto updateMovieDto, @MappingTarget MovieEntity movieEntity);
}