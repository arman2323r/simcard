package org.simcard.service;

import org.simcard.dto.CustomerDto;
import org.simcard.dto.SimcardDto;
import org.simcard.model.SimcardEntity;
import org.simcard.model.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SimcardService {
    void save(SimcardDto simcardDto);
    void update(SimcardDto simcardDto);

    void deleteById(Long id);

    SimcardDto findById(Long id);

    List<SimcardDto> findAll();
    Page<SimcardDto> findAll(Pageable pageable);
    public List<SimcardDto> findByStatus(Status status);
}
