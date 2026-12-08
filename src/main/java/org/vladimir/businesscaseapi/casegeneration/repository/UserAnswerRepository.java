package org.vladimir.businesscaseapi.casegeneration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.vladimir.businesscaseapi.casegeneration.model.UserAnswerEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserAnswerRepository
    extends JpaRepository<UserAnswerEntity, UUID>
{
    @Query(
    """
    SELECT ra.userAnswer FROM ReplyAnalysisEntity ra
        WHERE ra.userAnswer.businessCase.ref = :caseRef
                AND ra.status = 'Completed'
    """)
    Optional<UserAnswerEntity> findCompletedAnswerByCaseRef(
            @Param("caseRef") String caseRef
    );
}
