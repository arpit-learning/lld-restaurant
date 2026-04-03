package dev.arpit.restaurant.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BillResponseDto {
  private long id;
  private OrderResponseDto order;
  private double totalAmount;
  private double gst;
  private double serviceCharge;
  private String status;
}
