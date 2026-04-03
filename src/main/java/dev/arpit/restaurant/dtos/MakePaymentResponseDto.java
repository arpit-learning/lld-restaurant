package dev.arpit.restaurant.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MakePaymentResponseDto {
  private PaymentResponseDto paymentResponseDto;
}