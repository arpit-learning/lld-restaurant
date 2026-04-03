package dev.arpit.restaurant.mappers;

import dev.arpit.restaurant.dtos.MetaDataDto;
import dev.arpit.restaurant.exceptions.BaseException;

public class MetaDataDTOs {
  public static MetaDataDto getMetaDataDto(BaseException e) {
    return new MetaDataDto(
        e.getCode(),
        e.getMessage(),
        e.getDisplayMessage(),
        null,
        null
    );
  }
}
