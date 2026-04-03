package dev.arpit.restaurant.models;

import dev.arpit.restaurant.models.constants.BillStatus;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "restaurant_Bill")
public class Bill extends BaseModel {
  @OneToOne(optional = false)
  @JoinColumn(name = "order_id", referencedColumnName = "id")
  private Order order;
  private double totalAmount;
  private double gst;
  private double serviceCharge;
  @OneToOne
  @JoinColumn(name = "payment_id", referencedColumnName = "id")
  private Payment payment;
  @Enumerated(EnumType.ORDINAL)
  @Column(nullable = false)
  private BillStatus status;
}