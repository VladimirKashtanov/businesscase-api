package org.vladimir.businesscaseapi.businesscase.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@Table(name = "user_answer")
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class UserAnswerEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "business_case_id", nullable = false)
  private BusinessCaseEntity businessCase;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String letter;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @PrePersist
  protected void onCreate() {
    this.createdAt = LocalDateTime.now(ZoneId.of("Europe/Moscow"));
  }
}