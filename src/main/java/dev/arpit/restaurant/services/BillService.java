package dev.arpit.restaurant.services;

import dev.arpit.restaurant.dtos.ResponseCode;
import dev.arpit.restaurant.exceptions.InvalidBillIdException;
import dev.arpit.restaurant.models.Bill;
import dev.arpit.restaurant.repositories.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BillService implements IBillService {
  @Autowired
  private BillRepository billRepository;

  @Override
  public Bill findById(long billId) throws InvalidBillIdException {
    return billRepository
        .findById(billId)
        .orElseThrow(() ->
            new InvalidBillIdException(
                ResponseCode.RESTAURANT_FAILURE_400,
                "Could not bill with th id " + billId,
                "Could not bill"
            )
        );
  }
}
