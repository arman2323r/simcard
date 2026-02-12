package org.simcard.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.simcard.dto.SaleDto;
import org.simcard.mapper.SaleMapper;
import org.simcard.model.SaleEntity;
import org.simcard.repository.SaleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class SaleServiceImpl implements SaleService {

    private final SaleRepository saleRepository;
    private final SaleMapper saleMapper;

    @Transactional
    @Override
    public void save(SaleDto saleDto) {
        SaleEntity saleEntity = saleMapper.toEntity(saleDto);
        saleRepository.save(saleEntity);
    }


    @Transactional
    @Override
    public void update(SaleDto saleDto) {
        if (saleDto.getId() == null) {
            throw new IllegalArgumentException("اطلاعات فروش نامعتبر است.");
        }

        if (!saleRepository.existBySaleId(saleDto.getId())) {
            throw new RuntimeException("اطلاعات فروش مورد نظر یافت نشد.");
        }

        SaleEntity saleEntity = saleMapper.toEntity(saleDto);
        saleRepository.save(saleEntity);
    }


    @Transactional
    @Override
    public void deleteById(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("اطلاعات فروش نامعتبر است.");
        }

        if (!saleRepository.existBySaleId(id)) {
            throw new RuntimeException("اطلاعات فروش مورد نظر یافت نشد.");
        }

        saleRepository.deleteById(id);
    }


    @Override
    public SaleDto findById(Long id) {
        SaleEntity saleEntity = saleRepository.findById(id)
                                 .orElse(null);
        return saleMapper.toDto(saleEntity);
    }


    @Override
    public List<SaleDto> findAll() {
        return saleRepository.findAll().stream()
                .map(saleMapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public Page<SaleDto> findAll(Pageable pageable) {
        return saleRepository.findAll(pageable)
                .map(saleMapper::toDto);
    }


    @Override
    public Page<SaleDto> findByCustomerId(Long customerId , Pageable pageable) {
        return saleRepository.findByCustomerId(customerId,pageable)
                .map(saleMapper::toDto);
    }
}
