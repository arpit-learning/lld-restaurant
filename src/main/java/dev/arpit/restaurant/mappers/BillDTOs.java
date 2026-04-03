package dev.arpit.restaurant.mappers;

import dev.arpit.restaurant.dtos.BillResponseDto;
import dev.arpit.restaurant.models.Bill;

public class BillDTOs {
  public static BillResponseDto getBillResponseDto(Bill bill) {
    return new BillResponseDto(
        bill.getId(),
        OrderDTOs.getOrderResponseDto(bill.getOrder()),
        bill.getTotalAmount(),
        bill.getGst(),
        bill.getServiceCharge(),
        bill.getStatus().toString()
    );
  }
}
