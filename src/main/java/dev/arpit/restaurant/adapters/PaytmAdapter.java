
package dev.arpit.restaurant.adapters;

import dev.arpit.restaurant.libraries.paytm.PaytmApi;
import dev.arpit.restaurant.libraries.paytm.PaytmPaymentResponse;
import dev.arpit.restaurant.models.Bill;
import dev.arpit.restaurant.models.Payment;
import dev.arpit.restaurant.models.constants.PaymentStatus;
import org.springframework.stereotype.Component;

@Component
public class PaytmAdapter implements PaymentGatewayAdapter {
  private final PaytmApi paytmApi;

  public PaytmAdapter() {
        this.paytmApi = new PaytmApi();
    }

  @Override
  public Payment makePayment(Bill bill) {
    PaytmPaymentResponse paytmResponse = this.paytmApi.makePayment(bill.getId(), bill.getTotalAmount());

    return new Payment(
        bill,
        paytmResponse.getTxnId(),
        PaymentStatus.valueOf(paytmResponse.getPaymentStatus())
    );
  }
}