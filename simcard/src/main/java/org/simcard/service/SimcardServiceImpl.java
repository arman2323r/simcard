package org.simcard.service;

import lombok.RequiredArgsConstructor;
import org.simcard.dto.SimcardDto;
import org.simcard.mapper.CustomerMapper;
import org.simcard.mapper.SimcardMapper;
import org.simcard.model.CustomerEntity;
import org.simcard.model.SimcardEntity;
import org.simcard.model.Status;
import org.simcard.repository.CustomerRepository;
import org.simcard.repository.SimcardRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class SimcardServiceImpl implements SimcardService {

    private final SimcardRepository simcardRepository;
    private final SimcardMapper simcardMapper;


    @Transactional
    @Override
    public void save(SimcardDto simcardDto) {
        SimcardEntity simcardEntity = simcardMapper.toEntity(simcardDto);
        simcardRepository.save(simcardEntity);
    }


    @Transactional
    @Override
    public void update(SimcardDto simcardDto) {
        if (simcardDto.getId() == null) {
            throw new IllegalArgumentException("سیمکارت نامعتبر است.");
        }

        if (!simcardRepository.existsById(simcardDto.getId())) {
            throw new RuntimeException("سیمکارت مورد نظر یافت نشد.");
        }

        SimcardEntity simcardEntity = simcardMapper.toEntity(simcardDto);
        simcardRepository.save(simcardEntity);
    }


    @Transactional
    @Override
    public void deleteById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("سیمکارت نامعتبر است.");
        }

        if (!simcardRepository.existsById(id)) {
            throw new RuntimeException("سیمکارت مورد نظر یافت نشد.");
        }

        simcardRepository.deleteById(id);
    }


    @Override
    public SimcardDto findById(Long id) {
        SimcardEntity simcardEntity = simcardRepository.findById(id)
                .orElse(null);
        return simcardMapper.toDto(simcardEntity);
    }


    @Override
    public List<SimcardDto> findAll() {
        return simcardRepository.findAll().stream()
                .map(simcardMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<SimcardDto> findAll(Pageable pageable) {
        return simcardRepository.findAll(pageable)
                .map(simcardMapper::toDto);
    }

    @Override
    public List<SimcardDto> findByStatus(Status status) {
        return simcardRepository.findByStatus(status).stream()
                .map(simcardMapper::toDto)
                .collect(Collectors.toList());
    }
}
