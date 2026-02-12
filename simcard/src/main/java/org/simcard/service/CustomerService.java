package org.simcard.service;

import org.simcard.dto.CustomerDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerService {
    void save(CustomerDto customerDto);
    void update(CustomerDto customerDto);

    void deleteById(Long id);

    CustomerDto findById(Long id);

    List<CustomerDto> findAll();
    Page<CustomerDto> findAll(Pageable pageable);
}
