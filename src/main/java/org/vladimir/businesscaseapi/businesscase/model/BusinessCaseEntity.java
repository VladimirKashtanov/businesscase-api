package org.vladimir.businesscaseapi.businesscase.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@Table(name = "business_case")
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class BusinessCaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false, unique = true, insertable = false, updatable = false)
  @Generated(event = EventType.INSERT)
  private Long ref;

  @Column(nullable = false, length = 50)
  private String sender;

  @Column(nullable = false)
  private String subject;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String context;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String letter;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String task;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @PrePersist
  protected void onCreate() {
    this.createdAt = LocalDateTime.now(ZoneId.of("Europe/Moscow"));
  }
}