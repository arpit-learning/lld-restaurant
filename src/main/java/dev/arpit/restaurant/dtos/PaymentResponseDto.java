package dev.arpit.restaurant.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentResponseDto {
  private long id;
  private BillResponseDto bill;
  private String paymentTxnId;
  private String paymentStatus;
}
