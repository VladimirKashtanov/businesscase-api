package org.vladimir.businesscaseapi.businesscase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.vladimir.businesscaseapi.businesscase.model.UserAnswerEntity;

import java.util.UUID;

@Repository
public interface UserAnswerRepository
    extends JpaRepository<UserAnswerEntity, UUID>
{
    @Query(
    """
    SELECT COUNT(ra) > 0 FROM ReplyAnalysisEntity ra
        WHERE ra.userAnswer.businessCase.ref = :caseRef
                AND ra.status = 'Completed'
    """)
    Boolean existsCompletedAnswerByCaseRef(
            @Param("caseRef") String caseRef
    );
}
