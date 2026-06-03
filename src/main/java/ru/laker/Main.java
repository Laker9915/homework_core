package ru.laker;

public class Main {
    public static void main(String[] args) {
        CustomStringBuilder sb = new CustomStringBuilder();
        sb.append("Привет").append(null).append(" Мир!");

        System.out.println(sb);

        sb.undo().undo();

        System.out.println(sb);
    }
}