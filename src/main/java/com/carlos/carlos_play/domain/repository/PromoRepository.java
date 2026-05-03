package com.carlos.carlos_play.domain.repository;
import com.carlos.carlos_play.domain.dto.PromoDto;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PromoRepository  {

    List<PromoDto> getAll();
}
