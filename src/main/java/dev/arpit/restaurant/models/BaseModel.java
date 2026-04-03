package dev.arpit.restaurant.models;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseModel {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(nullable = false, unique = true)
  private long id;
  @CreatedDate
  @Column(nullable = false)
  private LocalDateTime createdAt;
  @CreatedBy
  private String createdBy;
  @LastModifiedDate
  @Column(nullable = false)
  private LocalDateTime updatedAt;
  @LastModifiedBy
  private String updatedBy;
}