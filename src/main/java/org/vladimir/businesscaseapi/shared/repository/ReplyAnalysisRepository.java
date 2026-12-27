package org.vladimir.businesscaseapi.shared.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.vladimir.businesscaseapi.shared.model.ReplyAnalysisEntity;

import java.util.UUID;

@Repository
public interface ReplyAnalysisRepository extends JpaRepository<ReplyAnalysisEntity, UUID> {}