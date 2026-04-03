
package dev.arpit.restaurant.adapters;

import dev.arpit.restaurant.libraries.razorpay.RazorpayApi;
import dev.arpit.restaurant.libraries.razorpay.RazorpayPaymentResponse;
import dev.arpit.restaurant.models.Bill;
import dev.arpit.restaurant.models.Payment;
import dev.arpit.restaurant.models.constants.PaymentStatus;
import org.springframework.stereotype.Component;

@Component
public class RazorpayAdapter implements PaymentGatewayAdapter {
  private final RazorpayApi razorpayApi;

  public RazorpayAdapter() {
        this.razorpayApi = new RazorpayApi();
    }

  @Override
  public Payment makePayment(Bill bill) {
    RazorpayPaymentResponse razorpayResponse = this.razorpayApi.processPayment(bill.getId(), bill.getTotalAmount());

    return new Payment(
        bill,
        razorpayResponse.getOrderId(),
        PaymentStatus.valueOf(razorpayResponse.getPaymentStatus())
    );
  }
}