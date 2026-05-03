package com.carlos.carlos_play.domain.service;

import com.carlos.carlos_play.domain.dto.MovieDto;
import com.carlos.carlos_play.domain.dto.PromoDto;
import com.carlos.carlos_play.domain.repository.PromoRepository;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PromoService {

    private final PromoRepository promoRepository;

    public PromoService(PromoRepository promoRepository) {
        this.promoRepository = promoRepository;
    }

    @Tool("Busca todaS las promociones que existan dentro de la plataforma")
    public List<PromoDto> getAllPromos(){
        return this.promoRepository.getAll();
    }


}
