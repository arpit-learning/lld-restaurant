package dev.arpit.restaurant.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "restaurant_order")
public class Order extends BaseModel {
  @ManyToOne(optional = false)
  @JoinColumn(name = "user_session_id", referencedColumnName = "id")
  private UserSession userSession;
  @ToString.Exclude
  @OneToMany
  @JoinColumn(name = "order_id", referencedColumnName = "id")
  private List<OrderItem> orderedItems;
  @OneToOne(mappedBy = "order")
  private Bill bill;
}