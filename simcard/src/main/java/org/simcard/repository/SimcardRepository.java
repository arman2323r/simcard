package org.simcard.repository;

import org.simcard.model.SimcardEntity;
import org.simcard.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SimcardRepository extends JpaRepository<SimcardEntity,Long> {
    public boolean existsById(Long SimcardId);
    public List<SimcardEntity> findByStatus(Status status);
}
