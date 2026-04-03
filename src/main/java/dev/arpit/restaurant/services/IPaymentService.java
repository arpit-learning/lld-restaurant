package dev.arpit.restaurant.services;

import dev.arpit.restaurant.models.Bill;
import dev.arpit.restaurant.models.Payment;

public interface IPaymentService {
    Payment makePayment(Bill bill);
}