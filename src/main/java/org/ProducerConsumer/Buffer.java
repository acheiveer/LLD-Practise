package org.ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;

public class Buffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;

    Buffer(int capacity){
        this.capacity=capacity;
    }

    // Producer puts data in the buffer
    public synchronized void produce(int value) throws InterruptedException {
        // If buffer is full → producer must wait
        while (queue.size() == capacity) {
            System.out.println("Buffer is full. Producer is waiting...");
            wait(); // releases the lock and waits
        }

        // Add produced item
        queue.add(value);
        System.out.println("Produced: " + value);

        // Notify waiting threads (maybe consumer waiting)
        notifyAll();
    }

    // Consumer consumes data from the buffer
    public synchronized int consume() throws InterruptedException {
        // If buffer is empty → consumer must wait
        while (queue.isEmpty()) {
            System.out.println("Buffer is empty. Consumer is waiting...");
            wait(); // releases the lock and waits
        }

        // Remove consumed item
        int value = queue.poll();
        System.out.println("Consumed: " + value);

        // Notify producer that space is available
        notifyAll();

        return value;
    }
}
