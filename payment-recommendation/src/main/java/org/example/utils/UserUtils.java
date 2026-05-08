package org.example.utils;

import java.util.Optional;
import org.example.models.User;

public class UserUtils {
    public static boolean isUpiEnabled(User user){
        return Optional.ofNullable(user.getUserContext()).map(userContext -> userContext.getDeviceContext().isUpiEnabled())
                .orElse(Boolean.FALSE);
    }
}
