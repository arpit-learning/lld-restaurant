package dev.arpit.restaurant.controllers;

import dev.arpit.restaurant.dtos.MakePaymentRequestDto;
import dev.arpit.restaurant.dtos.MakePaymentResponseDto;
import dev.arpit.restaurant.dtos.ResponseDto;
import dev.arpit.restaurant.models.Payment;
import dev.arpit.restaurant.services.IPaymentService;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

public interface IPaymentController {
  ResponseEntity<@NonNull ResponseDto<MakePaymentResponseDto>> makePayment(MakePaymentRequestDto makePaymentRequestDto);
}