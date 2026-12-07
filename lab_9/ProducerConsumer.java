
package lab_9;

import java.util.concurrent.atomic.AtomicInteger;

public class ProducerConsumer {

    // Потокобезпечний кільцевий буфер
    static class RingBuffer<T> {

        static class Node<T> {

            T value;
            Node<T> next;
        }

        private Node<T> head;
        private Node<T> tail;

        public RingBuffer(int capacity) {

            if (capacity <= 0) {
                throw new IllegalArgumentException();
            }

            head = new Node<>();
            Node<T> current = head;

            // Додатковий вузол для розрізнення
            // повного та порожнього буфера
            for (int i = 0; i < capacity; i++) {

                current.next = new Node<>();
                current = current.next;
            }

            // Замикання списку в кільце
            current.next = head;
            tail = head;
        }

        // Додавання елемента
        public synchronized void put(T value)
                throws InterruptedException {

            while (tail.next == head) {
                wait();
            }

            tail.value = value;
            tail = tail.next;

            notifyAll();
        }

        // Отримання елемента
        public synchronized T take()
                throws InterruptedException {

            while (head == tail) {
                wait();
            }

            T value = head.value;

            head.value = null;
            head = head.next;

            notifyAll();

            return value;
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        RingBuffer<String> buffer1 =
                new RingBuffer<>(10);

        RingBuffer<String> buffer2 =
                new RingBuffer<>(10);

        AtomicInteger messageCounter =
                new AtomicInteger(0);

        System.out.println(
                "=== PRODUCER-CONSUMER TEST ==="
        );

        // П'ять потоків-генераторів
        for (int i = 1; i <= 5; i++) {

            final int id = i;

            Thread producer = new Thread(() -> {

                try {

                    while (true) {

                        int number =
                                messageCounter.incrementAndGet();

                        String message =
                                "Потік № " + id
                                + " згенерував повідомлення "
                                + number;

                        buffer1.put(message);
                    }

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();
                }
            });

            producer.setDaemon(true);
            producer.start();
        }

        // Два потоки-перекладачі
        for (int i = 6; i <= 7; i++) {

            final int id = i;

            Thread translator = new Thread(() -> {

                try {

                    while (true) {

                        String message = buffer1.take();

                        String translated =
                                "Потік № " + id
                                + " переклав повідомлення: "
                                + message;

                        buffer2.put(translated);
                    }

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();
                }
            });

            translator.setDaemon(true);
            translator.start();
        }

        // Основний потік отримує 100 повідомлень
        for (int i = 1; i <= 100; i++) {

            String message = buffer2.take();

            System.out.println(i + ". " + message);
        }

        System.out.println(
                "\nTotal messages printed: 100"
        );

        System.out.println("Program finished.");
    }
}
