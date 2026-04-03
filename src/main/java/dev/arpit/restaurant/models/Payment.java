package dev.arpit.restaurant.models;

import dev.arpit.restaurant.models.constants.PaymentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToOne;
import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "restaurant_payment")
public class Payment extends BaseModel {
  @OneToOne(mappedBy = "payment", optional = false)
  private Bill bill;
  private String paymentTxnId;
  @Enumerated
  @Column(nullable = false)
  private PaymentStatus paymentStatus;
}