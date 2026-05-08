package org.example.utils;

import java.util.List;

public class CollectionUtils {
    public static <T> boolean isEmpty(List<T> iterable){
        return iterable == null || iterable.isEmpty();
    }
}
