package dev.arpit.restaurant.mappers;

import dev.arpit.restaurant.dtos.OrderItemResponseDto;
import dev.arpit.restaurant.models.OrderItem;

import java.util.List;

public class OrderItemDTOs {
  public static OrderItemResponseDto getOrderItemResponseDto(OrderItem orderItem) {
    return new OrderItemResponseDto(
        orderItem.getId(),
        MenuItemDTOs.getMenuItemResponseDto(orderItem.getMenuItem()),
        orderItem.getCount(),
        orderItem.getAmount()
    );
  }

  public static List<OrderItemResponseDto> getOrderItemsResponseDto(List<OrderItem> orderItems) {
    return orderItems.stream().map(OrderItemDTOs::getOrderItemResponseDto).toList();
  }
}
