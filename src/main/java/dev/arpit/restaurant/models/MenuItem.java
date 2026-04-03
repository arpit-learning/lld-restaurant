package dev.arpit.restaurant.models;

import dev.arpit.restaurant.models.constants.DietaryRequirement;
import dev.arpit.restaurant.models.constants.ItemType;
import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "restaurant_menu_item")
public class MenuItem extends BaseModel{
  @Column(nullable = false, unique = true)
  private String name;
  @Column(nullable = false)
  private String description;
  @Column(nullable = false)
  private double price;
  @Enumerated
  @Column(nullable = false)
  private ItemType itemType;
  @Enumerated
  @Column(nullable = false)
  private DietaryRequirement dietaryRequirement;
}