package org.vladimir.businesscaseapi.shared.model;

import jakarta.persistence.*;
import lombok.*;
import org.vladimir.businesscaseapi.casegeneration.model.UserAnswerEntity;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@Table(name = "reply_analysis")
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class ReplyAnalysisEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_answer_id", nullable = false, unique = true)
    private UserAnswerEntity userAnswer;

    @Column(nullable = false, unique = true, length = 20)
    private String ref;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, length = 20)
    private AnalysisStatus status;

    @Column
    private Integer overallScore;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime completedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
