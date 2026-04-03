package dev.arpit.restaurant.mappers;

import dev.arpit.restaurant.dtos.MenuItemResponseDto;
import dev.arpit.restaurant.models.MenuItem;

public class MenuItemDTOs {
  public static MenuItemResponseDto getMenuItemResponseDto(MenuItem menuItem) {
    return new MenuItemResponseDto(
        menuItem.getId(),
        menuItem.getName(),
        menuItem.getDescription(),
        menuItem.getPrice(),
        menuItem.getItemType().toString(),
        menuItem.getDietaryRequirement().toString()
    );
  }
}
