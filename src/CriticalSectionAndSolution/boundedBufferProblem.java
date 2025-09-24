package CriticalSectionAndSolution;
import java.util.concurrent.Semaphore;
class SharedBuffer{
    int item;
    Semaphore mutex = new Semaphore(1);
//    Only one thread (producer or consumer) can access the buffer at a time.
//    new Semaphore(1) → starts with 1 permit, meaning one person can enter.
//    If one thread acquires it, the other must wait until it is released.
    Semaphore empty = new Semaphore(1);
//    This counts how many empty slots are available in the buffer.
//    Since our buffer can hold only 1 item, it starts with 1 (one empty slot).
//    When the producer puts an item, this becomes 0 (no empty slot).
//    When consumer removes an item, it increases back to 1 (slot empty again).
    Semaphore full = new Semaphore(0);
//    This counts how many full slots (items ready to consume) are in the buffer.
//    At the beginning, it’s 0 because nothing is produced yet.
//    When producer produces an item, this becomes 1.
//    When consumer consumes that item, this becomes 0 again.
}
class Producer extends Thread {
    SharedBuffer buffer;

    Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        int value = 1;
        try {
            while (true) {
                buffer.empty.acquire();      // wait if no empty slot
                buffer.mutex.acquire();      // lock the buffer

                System.out.println("Producer produced: " + value);
                buffer.item = value++;       // put item in buffer

                buffer.mutex.release();      // unlock buffer
                buffer.full.release();       // signal that item is available

                Thread.sleep(1000);          // simulate time to produce
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
class Consumer extends Thread {
    SharedBuffer buffer;

    Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            while (true) {
                buffer.full.acquire();       // wait if buffer empty
                buffer.mutex.acquire();      // lock the buffer

                int val = buffer.item;       // take item
                System.out.println("Consumer consumed: " + val);

                buffer.mutex.release();      // unlock buffer
                buffer.empty.release();      // signal space available

                Thread.sleep(1500);          // simulate time to consume
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
public class boundedBufferProblem {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();

        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.start();
        consumer.start();

    }
}
