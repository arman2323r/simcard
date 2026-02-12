package org.simcard.repository;

import org.simcard.model.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity,Long> {

   public boolean existByCusromerId(Long cutomerId);
}
