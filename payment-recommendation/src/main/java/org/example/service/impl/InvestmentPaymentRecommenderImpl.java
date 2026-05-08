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

public class InvestmentPaymentRecommenderImpl extends LOBPaymentRecommender {
    @Override
    public LineOfBusiness lob() {
        return LineOfBusiness.INVESTMENT;
    }

    private int getPriority(PaymentInstrumentType paymentInstrumentType) {
        switch (paymentInstrumentType) {
            case UPI -> {
                return 0;
            }
            case DEBIT_CARD -> {
                return 1;
            }
            case NETBANKING -> {
                return 2;
            }
            default -> {
                return 3;
            }
        }
    }

    public InvestmentPaymentRecommenderImpl() {
        paymentInstrumentDetails.put(UPI, new PaymentInstrumentDetails(100_000L) {
            @Override
            public boolean isApplicable(User user, Cart cart) {
                return cart.getCartDetail().getCartAmount() <= getMaxLimit() && UserUtils.isUpiEnabled(user);
            }
        });
        paymentInstrumentDetails.put(DEBIT_CARD,new PaymentInstrumentDetails(150_000L) {
            @Override
            public boolean isApplicable(User user, Cart cart) {
                return cart.getCartDetail().getCartAmount() <= getMaxLimit();
            }
        });
        paymentInstrumentDetails.put(NETBANKING, new PaymentInstrumentDetails(150_000L) {
            @Override
            public boolean isApplicable(User user, Cart cart) {
                return cart.getCartDetail().getCartAmount() <= getMaxLimit();
            }
        });
    }

    @Override
    public List<PaymentInstrument> sortPaymentInstruments(List<PaymentInstrument> filteredInstruments, User user, Cart cart) {
        filteredInstruments.sort(Comparator.comparing(PaymentInstrument::getPaymentInstrumentType, (p1, p2) -> getPriority(p1) - getPriority(p2))
                .thenComparing(PaymentInstrument::getRelevanceScore, Comparator.reverseOrder()));
        return filteredInstruments;
    }
}
