package ru.laker;

import java.util.ArrayDeque;
import java.util.Deque;

public class BlockingQueue<T> {

    private final Deque<T> queue;
    private int capacity = 10;
    private final Object lock = new Object();

    public BlockingQueue() {
        this.queue = new ArrayDeque<>(capacity);
    }

    public BlockingQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new ArrayDeque<>(capacity);
    }

    public void enqueue(T element) throws InterruptedException {
        if (element == null) {
            throw new NullPointerException();
        }
        synchronized (lock) {
            while (size() == capacity) {
                lock.wait();
            }
            queue.addLast(element);
            lock.notifyAll();
        }
    }

    public T dequeue() throws InterruptedException {
        synchronized (lock) {
            while (size() == 0) {
                lock.wait();
            }
            T element = queue.pollFirst();
            lock.notifyAll();
            return element;
        }
    }

    public int size() {
        synchronized (lock) {
            return queue.size();
        }
    }
}
