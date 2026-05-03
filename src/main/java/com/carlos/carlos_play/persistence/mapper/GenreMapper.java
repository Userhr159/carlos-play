package com.carlos.carlos_play.persistence.mapper;

import com.carlos.carlos_play.domain.Genre;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class GenreMapper {

    @Named("stringToGenre")
    public static Genre stringToGenere(String genero){
        if(genero == null) return null;

        return switch (genero.toUpperCase()){
            case "ACCION" -> Genre.ACTION;
            case "COMEDIA"-> Genre.COMEDY;
            case "DRAMA" -> Genre.DRAMA;
            case "ANIMADA"-> Genre.ANIMATED;
            case "TERROR"-> Genre.HORROR;
            case "CIENCIA-FICCION"-> Genre.SCI_FI;
            default -> null;
        };
    }
    @Named("genreToString")
    public String genreToString(Genre genre){
        if(genre == null) return null;

        return switch (genre){
            case ACTION -> "ACCION";
            case COMEDY -> "COMEDIA";
            case DRAMA -> "DRAMA";
            case ANIMATED -> "ANIMADA";
            case HORROR -> "TERROR";
            case SCI_FI -> "CIENCIA-FICCION";
        };
    }
}
