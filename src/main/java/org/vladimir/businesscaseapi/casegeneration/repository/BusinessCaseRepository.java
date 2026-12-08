package org.vladimir.businesscaseapi.casegeneration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.vladimir.businesscaseapi.casegeneration.model.BusinessCaseEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface BusinessCaseRepository
    extends JpaRepository<BusinessCaseEntity, UUID>
{
    Optional<BusinessCaseEntity> findByRef(String ref);

    @Query(
    """
    SELECT bc.ref FROM BusinessCaseEntity bc
        WHERE bc.ref LIKE :prefix
            ORDER BY bc.ref DESC LIMIT 1
    """
    )
    Optional<String> finLastRefByPrefix(
            @Param("prefix") String prefix
    );
}
