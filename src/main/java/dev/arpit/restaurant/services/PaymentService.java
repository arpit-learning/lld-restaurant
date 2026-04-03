package dev.arpit.restaurant.services;

import dev.arpit.restaurant.adapters.PaymentGatewayAdapter;
import dev.arpit.restaurant.models.Bill;
import dev.arpit.restaurant.models.Payment;
import dev.arpit.restaurant.repositories.BillRepository;
import dev.arpit.restaurant.repositories.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements IPaymentService {
  private final PaymentGatewayAdapter paymentGatewayAdapter;
  @Autowired
  private PaymentRepository paymentRepository;

  public PaymentService (PaymentGatewayAdapter paymentGatewayAdapter) {
    this.paymentGatewayAdapter = paymentGatewayAdapter;
  }

  @Override
  public Payment makePayment(Bill bill) {
    return paymentRepository.save(paymentGatewayAdapter.makePayment(bill));
  }
}