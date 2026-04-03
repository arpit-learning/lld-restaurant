package dev.arpit.restaurant.mappers;

import dev.arpit.restaurant.dtos.UserSessionResponseDto;
import dev.arpit.restaurant.models.UserSession;

public class UserSessionDTOs {
  public static UserSessionResponseDto getUserSessionResponseDto(UserSession userSession) {
    return new UserSessionResponseDto(
        userSession.getId(),
        UserDTOs.getUserResponseDto(userSession.getUser()),
        userSession.getSessionStatus().toString()
    );
  }
}
