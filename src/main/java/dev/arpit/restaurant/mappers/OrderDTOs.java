package dev.arpit.restaurant.mappers;

import dev.arpit.restaurant.dtos.OrderResponseDto;
import dev.arpit.restaurant.models.Order;

public class OrderDTOs {
  public static OrderResponseDto getOrderResponseDto(Order order) {
    return new OrderResponseDto(
        order.getId(),
        UserSessionDTOs.getUserSessionResponseDto(order.getUserSession()),
        OrderItemDTOs.getOrderItemsResponseDto(order.getOrderedItems())
    );
  }
}
