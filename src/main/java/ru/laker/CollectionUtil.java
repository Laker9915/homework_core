package ru.laker;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CollectionUtil {

    private CollectionUtil() {
    }

    public static <T> Map<T, Long> countElements(T[] array) {
        return Arrays.stream(array).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }
}
