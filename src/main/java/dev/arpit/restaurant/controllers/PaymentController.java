package dev.arpit.restaurant.controllers;

import dev.arpit.restaurant.dtos.*;
import dev.arpit.restaurant.exceptions.BaseException;
import dev.arpit.restaurant.mappers.MetaDataDTOs;
import dev.arpit.restaurant.mappers.PaymentDTOs;
import dev.arpit.restaurant.models.Bill;
import dev.arpit.restaurant.models.Payment;
import dev.arpit.restaurant.services.IBillService;
import dev.arpit.restaurant.services.IPaymentService;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController implements IPaymentController {
  @Autowired
  private IPaymentService iPaymentService;
  @Autowired
  private IBillService iBillService;

  @Override
  public ResponseEntity<@NonNull ResponseDto<MakePaymentResponseDto>> makePayment(MakePaymentRequestDto makePaymentRequestDto) {
    ResponseDto<MakePaymentResponseDto> responseDto = new ResponseDto<>();

    try {
      long billId = makePaymentRequestDto.getBillId();
      Bill bill = iBillService.findById(billId);

        Payment payment = iPaymentService.makePayment(bill);
        responseDto.setData(PaymentDTOs.getMakePaymentResponseDto(payment));
        responseDto.setMeta(
            new MetaDataDto(
                ResponseCode.RESTAURANT_SUCCESS_200,
                "Bill paid successfully",
                "Bill paid successfully",
                null,
                null
            )
        );

        return ResponseEntity.ok(responseDto);
    } catch(BaseException e) {
        responseDto.setMeta(MetaDataDTOs.getMetaDataDto(e));

      ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
      return bodyBuilder.body(responseDto);
    }
  }
}