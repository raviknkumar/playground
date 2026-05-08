package org.example.models;

import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public abstract class PaymentInstrumentDetails {

    private Long maxLimit;

    private Boolean active = Boolean.TRUE;

    protected PaymentInstrumentDetails(Long maxLimit) {
        this(maxLimit, true);
    }

    protected PaymentInstrumentDetails(Long maxLimit, Boolean active) {
        this.maxLimit = maxLimit;
        this.active = active;
    }

    public abstract boolean isApplicable(User user, Cart cart);
}
