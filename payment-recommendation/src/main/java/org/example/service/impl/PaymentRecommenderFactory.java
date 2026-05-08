package org.example.service.impl;

import java.util.HashMap;
import java.util.Map;
import org.example.enums.LineOfBusiness;
import org.example.service.LOBPaymentRecommender;

public class PaymentRecommenderFactory {
    static Map<LineOfBusiness, LOBPaymentRecommender> handlers = new HashMap<>();

    static  {
        CommercePaymentRecommenderImpl commercePaymentRecommender = new CommercePaymentRecommenderImpl();
        CreditCardPaymentRecommenderImpl creditCardPaymentRecommender = new CreditCardPaymentRecommenderImpl();
        InvestmentPaymentRecommenderImpl investmentPaymentRecommender = new InvestmentPaymentRecommenderImpl();

        handlers.put(commercePaymentRecommender.lob(), commercePaymentRecommender);
        handlers.put(creditCardPaymentRecommender.lob(), creditCardPaymentRecommender);
        handlers.put(investmentPaymentRecommender.lob(), investmentPaymentRecommender);
    }

    public static LOBPaymentRecommender getPaymentRecommender(LineOfBusiness lob) {
        return handlers.get(lob);
    }
}
