package org.example.validator;

import org.example.enums.LineOfBusiness;
import org.example.models.Cart;

public class CartValidator {
    public static CartValidator INSTANCE;
    static {
        INSTANCE = new CartValidator();
    }

    public void validateCart(Cart cart) {
        LineOfBusiness lineOfBusiness = cart.getLineOfBusiness();
        if(lineOfBusiness == null){
            throw new RuntimeException("The line of business is not supported");
        }
    }
}
