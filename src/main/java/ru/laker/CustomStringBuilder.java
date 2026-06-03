package ru.laker;

import java.util.ArrayDeque;
import java.util.Deque;

public class CustomStringBuilder {

    private char[] value;

    private int capacity;

    private int count = 0;

    private final CustomStringBuilderCaretaker caretaker = new CustomStringBuilderCaretaker();

    public CustomStringBuilder() {
        this.capacity = 16;
        this.value = new char[capacity];
        saveState();
    }

    public CustomStringBuilder(int initCapacity) {
        if (initCapacity < 0) {
            throw new NegativeArraySizeException();
        }
        this.capacity = initCapacity;
        this.value = new char[capacity];
        saveState();
    }

    public CustomStringBuilder(String str) {
        if (str == null) {
            this.capacity = 16;
            this.value = new char[capacity];
            saveState();
            return;
        }

        this.count = str.length();
        this.capacity = count + 16;
        this.value = new char[capacity];
        putStringAtCount(str);
        saveState();
    }

    public CustomStringBuilder(CustomStringBuilder sb) {
        this.count = sb.count;
        this.capacity = sb.capacity;
        this.value = new char[capacity];
        System.arraycopy(sb.value, 0, value, 0, count);
        saveState();
    }


    public CustomStringBuilder append(String str) {
        saveState();
        if (str == null) {
            appendNull();
        } else {
            putStringAtCount(str);
        }
        return this;
    }

    public CustomStringBuilder undo() {
        CustomStringBuilderMemento previousState = caretaker.undo();
        if (previousState != null) {
            this.count = previousState.getCountMemento();
            this.value = previousState.getValueMemento();
            this.capacity = value.length;
        }
        return this;
    }

    private void saveState() {
        caretaker.save(new CustomStringBuilderMemento(this.count, this.value));
    }

    private void putStringAtCount(String str) {
        char[] newCharArr = str.toCharArray();

        int neededLength = this.count + newCharArr.length;

        while (neededLength > capacity) {
            increaseCapacity(neededLength);
        }

        System.arraycopy(newCharArr, 0, value, count, newCharArr.length);
        this.count += newCharArr.length;
    }

    private void increaseCapacity(int minCapacity) {
        int newCapacity = Math.max(capacity * 2, minCapacity);
        char[] newCharArr = new char[newCapacity];
        System.arraycopy(value, 0, newCharArr, 0, count);
        this.value = newCharArr;
        this.capacity = newCapacity;
    }

    private void appendNull() {
        final char[] NULL_CHARS = {'n', 'u', 'l', 'l'};

        int neededLength = this.count + NULL_CHARS.length;

        while (neededLength > capacity) {
            increaseCapacity(neededLength);
        }

        System.arraycopy(NULL_CHARS, 0, value, this.count, NULL_CHARS.length);
        this.count = neededLength;
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }

    private class CustomStringBuilderCaretaker {

        private Deque<CustomStringBuilderMemento> history = new ArrayDeque<>();

        public void save(CustomStringBuilderMemento memento) {
            history.offerLast(memento);
        }

        public CustomStringBuilderMemento undo() {
            return history.pollLast();
        }
    }

    private class CustomStringBuilderMemento {
        private final int countMemento;
        private final char[] valueMemento;

        public CustomStringBuilderMemento(int count, char[] value) {
            this.countMemento = count;
            this.valueMemento = value.clone();
        }

        public int getCountMemento() {
            return countMemento;
        }

        public char[] getValueMemento() {
            return valueMemento;
        }
    }
}
