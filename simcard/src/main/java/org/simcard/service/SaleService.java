package org.simcard.service;

import org.simcard.dto.SaleDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SaleService {
    void save(SaleDto saleDto);
    void update(SaleDto saleDto);

    void deleteById(Long id);

    SaleDto findById(Long id);

    List<SaleDto> findAll();
    Page<SaleDto> findAll(Pageable pageable);

    Page<SaleDto> findByCustomerId(Long customerId , Pageable pageable);
}
