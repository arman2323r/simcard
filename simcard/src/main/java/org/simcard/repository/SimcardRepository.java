package org.simcard.repository;

import org.simcard.model.SimcardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SimcardRepository extends JpaRepository<SimcardEntity,Long> {
    public boolean existBySimcardId(Long SimcardId);
}
