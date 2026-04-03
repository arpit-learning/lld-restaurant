package dev.arpit.restaurant.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponseDto {
  private long id;
  private UserSessionResponseDto userSession;
  private List<OrderItemResponseDto> orderedItems;
}
