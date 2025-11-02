package org.ProducerConsumer;

public class ProducerConsumer {
    public static void main(String[] args) {
        Buffer buffer = new Buffer(5); // shared queue with capacity 5
        Thread Producerthread = new Thread(new Producer(buffer), "Producer");
        Thread Consumerthread = new Thread(new Consumer(buffer), "Consumer");

        Producerthread.start();
        Consumerthread.start();
    }
}

