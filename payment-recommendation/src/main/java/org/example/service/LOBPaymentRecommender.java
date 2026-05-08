package org.example.service;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.example.enums.LineOfBusiness;
import org.example.enums.PaymentInstrumentType;
import org.example.models.Cart;
import org.example.models.PaymentInstrument;
import org.example.models.PaymentInstrumentDetails;
import org.example.models.User;
import org.example.models.UserPaymentInstrument;

public abstract class LOBPaymentRecommender {

    protected Map<PaymentInstrumentType, PaymentInstrumentDetails> paymentInstrumentDetails = new EnumMap<>(PaymentInstrumentType.class);

    public abstract LineOfBusiness lob();

    public List<PaymentInstrument> filterPaymentInstruments(User user, Cart cart) {
        final UserPaymentInstrument userPaymentInstrument = user.getUserPaymentInstrument();
        return new ArrayList<>(userPaymentInstrument.getPaymentInstruments()
                                                     .stream()
                                                     .filter(paymentInstrument -> paymentInstrumentDetails.get(paymentInstrument.getPaymentInstrumentType()).isApplicable(user, cart))
                                                     .toList());
    }

    public abstract List<PaymentInstrument> sortPaymentInstruments(List<PaymentInstrument> filteredInstruments, User user, Cart cart);
}
