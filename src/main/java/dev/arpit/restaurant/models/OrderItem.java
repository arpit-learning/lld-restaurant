package dev.arpit.restaurant.models;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "restaurant_order_item")
public class OrderItem extends BaseModel {
  @ManyToOne(optional = false)
  @JoinColumn(name = "order_id", referencedColumnName = "id")
  private Order order;
  @ManyToOne(optional = false)
  @JoinColumn(name = "menu_item_id", referencedColumnName = "id")
  private MenuItem menuItem;
  @Column(nullable = false)
  private int count;
  @Column(nullable = false)
  private double amount;
}