package org.simcard.repository;

import org.simcard.model.CustomerEntity;
import org.simcard.model.SaleEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleRepository extends JpaRepository<SaleEntity , Long> {
    Page<SaleEntity> findByCustomerId(Long customerId , Pageable pageable);

    public boolean existBySaleId(Long saleId);
}
