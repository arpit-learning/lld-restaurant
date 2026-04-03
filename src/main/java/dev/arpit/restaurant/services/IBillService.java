package dev.arpit.restaurant.services;

import dev.arpit.restaurant.exceptions.InvalidBillIdException;
import dev.arpit.restaurant.models.Bill;

public interface IBillService {
  Bill findById(long billId) throws InvalidBillIdException;
}
