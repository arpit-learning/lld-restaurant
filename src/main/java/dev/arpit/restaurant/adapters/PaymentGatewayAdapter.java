package dev.arpit.restaurant.adapters;

import dev.arpit.restaurant.models.Bill;
import dev.arpit.restaurant.models.Payment;

public interface PaymentGatewayAdapter {
    Payment makePayment(Bill bill);
}