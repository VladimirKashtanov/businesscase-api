package org.vladimir.businesscaseapi.businesscase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vladimir.businesscaseapi.businesscase.model.BusinessCaseEntity;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BusinessCaseRepository extends JpaRepository<BusinessCaseEntity, UUID> {

  Optional<BusinessCaseEntity> findByRef(Long ref);
}