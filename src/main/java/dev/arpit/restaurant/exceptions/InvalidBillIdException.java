package dev.arpit.restaurant.exceptions;

import dev.arpit.restaurant.dtos.ResponseCode;

public class InvalidBillIdException extends BaseException {
  public InvalidBillIdException (ResponseCode responseCode, String message, String displayMessage) {
    super(responseCode, message, displayMessage);
  }
}
