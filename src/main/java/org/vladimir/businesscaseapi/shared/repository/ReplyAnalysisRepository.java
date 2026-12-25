package org.vladimir.businesscaseapi.shared.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.vladimir.businesscaseapi.shared.model.ReplyAnalysisEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReplyAnalysisRepository
    extends JpaRepository<ReplyAnalysisEntity, UUID>
{
    @Query(
    """
    SELECT ra from ReplyAnalysisEntity ra
        WHERE ra.userAnswer.businessCase.ref = :caseRef
            AND ra.status = 'Completed'
    """
    )
    Optional<ReplyAnalysisEntity> findCompletedAnalysisByCaseRef(
            @Param("caseRef") String caseRef
    );

    @Query(
            """
            SELECT ra.ref FROM ReplyAnalysisEntity ra
                WHERE ra.ref LIKE :prefix
                    ORDER BY ra.ref DESC LIMIT 1
            """
    )
    Optional<String> findLastRefByPrefix(
            @Param("prefix") String prefix
    );
}
