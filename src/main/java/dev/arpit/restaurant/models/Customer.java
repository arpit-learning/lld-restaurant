package dev.arpit.restaurant.models;

import jakarta.persistence.Entity;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "restaurant_customer")
public class Customer extends User {
  private User user;
  private int visitCounts;
}