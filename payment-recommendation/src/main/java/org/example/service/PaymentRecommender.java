package org.example.service;

import java.util.List;
import org.example.models.Cart;
import org.example.models.PaymentInstrument;
import org.example.models.User;

public interface PaymentRecommender {
    List<PaymentInstrument> recommendPaymentInstruments(final User user, final Cart cart);
}
