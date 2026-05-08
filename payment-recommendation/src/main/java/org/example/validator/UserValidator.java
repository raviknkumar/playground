package org.example.validator;

import org.example.models.User;

public class UserValidator {
    public static UserValidator INSTANCE;

    static {
        INSTANCE = new UserValidator();
    }

    public void validateUser(User user) {
        // Add impl
    }
}
