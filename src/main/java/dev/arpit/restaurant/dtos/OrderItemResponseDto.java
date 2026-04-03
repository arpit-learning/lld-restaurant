package dev.arpit.restaurant.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderItemResponseDto {
  private long id;
  private MenuItemResponseDto menuItem;
  private int count;
  private double amount;
}
