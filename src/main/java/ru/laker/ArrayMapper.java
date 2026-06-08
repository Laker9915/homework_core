package ru.laker;

import java.util.Arrays;
import java.util.function.UnaryOperator;

public class ArrayMapper {

    private ArrayMapper() {
    }

    public static <T> T[] arrayMapping(T[] array, UnaryOperator<T> operator) {
        return Arrays.stream(array)
                .map(operator)
                .toArray(size -> Arrays.copyOf(array, size));
    }
}
