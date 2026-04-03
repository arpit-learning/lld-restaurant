package dev.arpit.restaurant.mappers;

import dev.arpit.restaurant.dtos.MakePaymentResponseDto;
import dev.arpit.restaurant.dtos.PaymentResponseDto;
import dev.arpit.restaurant.models.Payment;

public class PaymentDTOs {
  public static MakePaymentResponseDto getMakePaymentResponseDto(Payment payment) {
    return new MakePaymentResponseDto(
      PaymentDTOs.getPaymentResponseDto(payment)
    );
  }

  public static PaymentResponseDto getPaymentResponseDto(Payment payment) {
    return new PaymentResponseDto(
        payment.getId(),
        BillDTOs.getBillResponseDto(payment.getBill()),
        payment.getPaymentTxnId(),
        payment.getPaymentStatus().toString()
    );
  }
}
