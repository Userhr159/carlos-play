package com.carlos.carlos_play.web.controller;

import com.carlos.carlos_play.domain.dto.PromoDto;
import com.carlos.carlos_play.domain.service.PlaziPlayAiService;
import com.carlos.carlos_play.domain.service.PromoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//Controlador de PROMO
@RestController
@RequestMapping("/promotions")
@Tag(name = "promotions", description = "Operations about promotions of PlatziPlay")
public class PromoController {
    private final PromoService promoService;
    private final PlaziPlayAiService plaziPlayAiService;

    public PromoController(PromoService promoService, PlaziPlayAiService plaziPlayAiService) {
        this.promoService = promoService;
        this.plaziPlayAiService = plaziPlayAiService;
    }

    @GetMapping
    public ResponseEntity<List<PromoDto>> getAllPromos(){
        return ResponseEntity.ok(this.promoService.getAllPromos());
    }
}
