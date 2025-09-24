package CriticalSectionAndSolution;
import java.util.concurrent.Semaphore;
class Philosopher extends Thread {
    int id;
    Semaphore leftChopstick, rightChopstick;

    Philosopher(int id, Semaphore left, Semaphore right) {
        this.id = id;
        this.leftChopstick = left;
        this.rightChopstick = right;
    }

    public void run() {
        try {
            while (true) {
                // Thinking
                System.out.println("Philosopher " + id + " is thinking.");
                Thread.sleep((int) (Math.random() * 1000));

                // Pick up chopsticks
                leftChopstick.acquire();
                System.out.println("Philosopher " + id + " picked up left chopstick.");

                rightChopstick.acquire();
                System.out.println("Philosopher " + id + " picked up right chopstick.");

                // Eating
                System.out.println("Philosopher " + id + " is eating.");
                Thread.sleep((int) (Math.random() * 1000));

                // Put down chopsticks
                leftChopstick.release();
                rightChopstick.release();
                System.out.println("Philosopher " + id + " put down chopsticks.");
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
public class DiningPhilosophers {
    public static void main(String[] args) {
        int n = 5;
        Semaphore[] chopsticks = new Semaphore[n];

        // Initialize chopsticks
        for (int i = 0; i < n; i++) {
            chopsticks[i] = new Semaphore(1);
        }

        // Create philosophers
        for (int i = 0; i < n; i++) {
            Semaphore left = chopsticks[i];
            Semaphore right = chopsticks[(i + 1) % n];

            // To avoid deadlock: last philosopher picks right first
            if (i == n - 1) {
                new Philosopher(i, right, left).start();
            } else {
                new Philosopher(i, left, right).start();
            }
        }
    }
}
