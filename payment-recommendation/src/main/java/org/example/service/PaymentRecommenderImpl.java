package org.example.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.example.enums.LineOfBusiness;
import org.example.enums.PaymentInstrumentType;
import org.example.models.Cart;
import org.example.models.PaymentInstrument;
import org.example.models.User;
import org.example.models.UserPaymentInstrument;
import org.example.service.impl.PaymentRecommenderFactory;
import org.example.utils.CollectionUtils;
import org.example.validator.CartValidator;
import org.example.validator.UserValidator;

public class PaymentRecommenderImpl implements PaymentRecommender {
    @Override
    public List<PaymentInstrument> recommendPaymentInstruments(User user, Cart cart) {
        List<PaymentInstrument> finalPaymentInstruments = new ArrayList<>();
        List<PaymentInstrument> paymentInstruments = Optional.ofNullable(user.getUserPaymentInstrument())
                                                             .map(UserPaymentInstrument::getPaymentInstruments).orElse(new ArrayList<>());
        validateRequest(user, cart);
        if (CollectionUtils.isEmpty(paymentInstruments)) {
            return finalPaymentInstruments;
        }

        LineOfBusiness lineOfBusiness = cart.getLineOfBusiness();
        Map<PaymentInstrumentType, List<PaymentInstrument>> paymentInstrumentMap = user.getUserPaymentInstrument().getPaymentInstruments().stream()
                                                                                       .collect(Collectors.groupingBy(
                                                                                               PaymentInstrument::getPaymentInstrumentType));

        LOBPaymentRecommender paymentRecommender = PaymentRecommenderFactory.getPaymentRecommender(lineOfBusiness);
        List<PaymentInstrument> filteredPaymentInstruments = paymentRecommender.filterPaymentInstruments(user, cart);
        return paymentRecommender.sortPaymentInstruments(filteredPaymentInstruments, user, cart);
    }

    private static void validateRequest(User user, Cart cart) {
        UserValidator.INSTANCE.validateUser(user);
        CartValidator.INSTANCE.validateCart(cart);
    }
}
