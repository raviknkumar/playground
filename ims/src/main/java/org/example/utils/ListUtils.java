package org.example.utils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ListUtils {

    public static <E> boolean isEmpty(final List<E> list) {
        return list == null || list.isEmpty();
    }

    public static <E> List<E> intersection(final List<? extends E> list1, final List<? extends E> list2) {

        if (isEmpty(list1) || isEmpty(list2)) {
            return new ArrayList<>();
        }
        final List<E> result = new ArrayList<>();
        List<? extends E> smaller = list1;
        List<? extends E> larger = list2;
        if (list1.size() > list2.size()) {
            smaller = list2;
            larger = list1;
        }

        final HashSet<E> hashSet = new HashSet<>(smaller);

        for (final E e : larger) {
            if (hashSet.contains(e)) {
                result.add(e);
                hashSet.remove(e);
            }
        }
        return result;
    }
}
