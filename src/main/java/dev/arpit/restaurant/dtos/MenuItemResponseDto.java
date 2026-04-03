package dev.arpit.restaurant.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MenuItemResponseDto {
  private long id;
  private String name;
  private String description;
  private double price;
  private String itemType;
  private String dietaryRequirement;
}
