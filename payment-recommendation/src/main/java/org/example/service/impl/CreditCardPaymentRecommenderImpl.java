package org.example.service.impl;

import static org.example.enums.PaymentInstrumentType.*;
import java.util.Comparator;
import java.util.List;
import org.example.enums.LineOfBusiness;
import org.example.enums.PaymentInstrumentType;
import org.example.models.Cart;
import org.example.models.PaymentInstrument;
import org.example.models.PaymentInstrumentDetails;
import org.example.models.User;
import org.example.service.LOBPaymentRecommender;
import org.example.utils.UserUtils;

public class CreditCardPaymentRecommenderImpl extends LOBPaymentRecommender {
    @Override
    public LineOfBusiness lob() {
        return LineOfBusiness.CREDIT_CARD_BILL_PAYMENT;
    }

    private Integer getPriority(PaymentInstrumentType paymentInstrumentType) {
        switch (paymentInstrumentType) {
            case UPI -> {
                return 0;
            }
            case NETBANKING -> {
                return 1;
            }
            case DEBIT_CARD -> {
                return 2;
            }
            default -> {
                return 3;
            }
        }
    }

    public CreditCardPaymentRecommenderImpl() {
        paymentInstrumentDetails.put(UPI, new PaymentInstrumentDetails(200_000L) {
            @Override
            public boolean isApplicable(User user, Cart cart) {
                return cart.getCartDetail().getCartAmount() <= getMaxLimit() && UserUtils.isUpiEnabled(user);
            }
        });
        paymentInstrumentDetails.put(DEBIT_CARD, new PaymentInstrumentDetails(200_000L) {
            @Override
            public boolean isApplicable(User user, Cart cart) {
                return cart.getCartDetail().getCartAmount() <= getMaxLimit();
            }
        });
        paymentInstrumentDetails.put(NETBANKING,new PaymentInstrumentDetails(200_000L) {
            @Override
            public boolean isApplicable(User user, Cart cart) {
                return cart.getCartDetail().getCartAmount() <= getMaxLimit();
            }
        });
    }

    public List<PaymentInstrumentType> sortedByRelevance() {
        return List.of(UPI, NETBANKING, DEBIT_CARD);
    }

    @Override
    public List<PaymentInstrument> sortPaymentInstruments(List<PaymentInstrument> filteredInstruments, User user, Cart cart) {
        final Comparator<PaymentInstrument> instrumentTypeComparator = Comparator.comparing(c -> getPriority(c.getPaymentInstrumentType()));
        final Comparator<PaymentInstrument> relevanceComparator = Comparator.comparing(PaymentInstrument::getRelevanceScore);
        filteredInstruments.sort(instrumentTypeComparator.thenComparing(relevanceComparator).reversed());
        return filteredInstruments;
    }
}
