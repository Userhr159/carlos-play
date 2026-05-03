package com.carlos.carlos_play.domain.dto;
import com.carlos.carlos_play.domain.Genre;
import jakarta.validation.constraints.*;
import java.time.LocalDate;


public record MovieDto(
        Long id,
        @NotBlank(message = "el titulo es obligatorio")
        String title,
        @Positive(message = "El valor de la duracion debe ser un numero positivo")
        Integer duration,
        Genre genre,
        @PastOrPresent(message = "La fecha de lanzamiento debe ser anterior o igual a la actual")
        LocalDate releaseDate,
        @Min(value = 0, message = "El valor minimo de calificacion debe ser cero")
        @Max(value = 5, message = "El valor maximo de la calificacion debe ser cinco")
        Double rating,

        Boolean available
) {

}
