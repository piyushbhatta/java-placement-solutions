package CriticalSectionAndSolution;

import java.util.concurrent.Semaphore;

class SharedData {
    int data = 0;  // shared resource
    int readerCount = 0; // number of active readers

    // Semaphores
    Semaphore mutex = new Semaphore(1);   // to protect readerCount
    Semaphore wrt = new Semaphore(1);     // to give lock to writer
}

class Reader extends Thread {
    SharedData shared;
    int readerId;

    Reader(SharedData shared, int id) {
        this.shared = shared;
        this.readerId = id;
    }

    public void run() {
        try {
            while (true) {
// Entry Section
//shared.mutex.acquire();
//Locks access to readerCount so only one reader updates it at a time.
//Prevents race condition while increasing/decreasing readers.
//shared.readerCount++;
//Increases the number of readers currently reading.
//if (shared.readerCount == 1)
//If this is the first reader, it blocks writers (shared.wrt.acquire()) so no writer can write while readers are active.
//shared.mutex.release();
//Releases the lock so other readers can also check and enter.
                shared.mutex.acquire();         // lock for readerCount
                shared.readerCount++;
                if (shared.readerCount == 1) { // first reader locks writers
                    shared.wrt.acquire();
                }
                shared.mutex.release();

                // Critical Section
                System.out.println("Reader " + readerId + " reads: " + shared.data);
                Thread.sleep(1000);

                // Exit Section
                shared.mutex.acquire();
                shared.readerCount--;
                if (shared.readerCount == 0) { // last reader unlocks writers
                    shared.wrt.release();
                }
                shared.mutex.release();

                Thread.sleep(1000); // simulate some delay
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class Writer extends Thread {
    SharedData shared;
    int writerId;

    Writer(SharedData shared, int id) {
        this.shared = shared;
        this.writerId = id;
    }

    public void run() {
        try {
            while (true) {
                shared.wrt.acquire();   // writer wants exclusive access

                // Critical Section
                shared.data++;
                System.out.println("Writer " + writerId + " writes: " + shared.data);
                Thread.sleep(1500);

                shared.wrt.release();   // release lock

                Thread.sleep(2000); // simulate some delay
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class ReaderWriterProblem {
    public static void main(String[] args) {
        SharedData shared = new SharedData();

        // create readers and writers
        for (int i = 1; i <= 3; i++) {
            new Reader(shared, i).start();
        }

        for (int i = 1; i <= 2; i++) {
            new Writer(shared, i).start();
        }
    }
}

