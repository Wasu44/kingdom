package kingdom.catalogue;

import java.util.concurrent.locks.ReentrantLock;

public class Catalogue {

    private static volatile Catalogue instance;

    private static final ReentrantLock lock = new ReentrantLock();

    private Catalogue() {

    }

    public static Catalogue getInstance() {

        if (instance == null) {
            lock.lock();
            try {

                if (instance == null) {
                    instance = new Catalogue();
                }
            } finally {
                lock.unlock();
            }
        }
        return instance;
    }

    public synchronized void log(String message) {

        System.out.printf("[Catalogue] %s: %s%n", Thread.currentThread().getName(), message);
    }
}