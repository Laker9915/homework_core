package ru.laker;

public class Main {
    public static void main(String[] args) {
        System.out.println(CollectionUtil.countElements("AAAbBbC".chars()
                .mapToObj(c -> (char) c)
                .toArray()));
    }
}