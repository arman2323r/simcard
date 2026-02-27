package org.simcard.service;

import lombok.RequiredArgsConstructor;
import org.simcard.dto.CustomerDto;
import org.simcard.mapper.CustomerMapper;
import org.simcard.model.CustomerEntity;
import org.simcard.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Transactional
    @Override
    public void save(CustomerDto customerDto) {
        System.out.println(customerDto.getId());
       CustomerEntity customerEntity = customerMapper.toEntity(customerDto);
        customerRepository.save(customerEntity);
    }


    @Transactional
    @Override
    public void update(CustomerDto customerDto) {
        if (customerDto.getId() == null) {
            throw new IllegalArgumentException(" مشتری نامعتبر است.");
        }

        if (!customerRepository.existsById(customerDto.getId())) {
            throw new RuntimeException("مشتری  مورد نظر یافت نشد.");
        }

        CustomerEntity customerEntity = customerMapper.toEntity(customerDto);
        customerRepository.save(customerEntity);
    }


    @Transactional
    @Override
    public void deleteById(Long id) {

        if (id == null) {
            throw new IllegalArgumentException(" مشتری نامعتبر است.");
        }

        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("مشتری مورد نظر یافت نشد");
        }

        customerRepository.deleteById(id);
    }


    @Override
    public CustomerDto findById(Long id) {
        CustomerEntity customerEntity = customerRepository.findById(id)
                                                    .orElse(null);
        return customerMapper.toDto(customerEntity);
    }

    @Override
    public List<CustomerDto> findAll() {
        return customerRepository.findAll().stream()
                .map(customerMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<CustomerDto> findAll(Pageable pageable) {
        return customerRepository.findAll(pageable)
                .map(customerMapper::toDto);
    }
}
