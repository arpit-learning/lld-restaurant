package dev.arpit.restaurant.mappers;

import dev.arpit.restaurant.dtos.UserResponseDto;
import dev.arpit.restaurant.models.User;

public class UserDTOs {
  public static UserResponseDto getUserResponseDto(User user) {
    return new UserResponseDto(
        user.getId(),
        user.getName(),
        user.getEmail(),
        user.getMobile(),
        user.getUserType().toString()
    );
  }
}
