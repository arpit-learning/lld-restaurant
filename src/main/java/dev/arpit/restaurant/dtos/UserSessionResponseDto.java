package dev.arpit.restaurant.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserSessionResponseDto {
  private long id;
  private UserResponseDto user;
  private String sessionStatus;
}
