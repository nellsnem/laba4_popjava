package org.example;

import java.util.concurrent.Semaphore;

public class Table {
    private final Semaphore[] forks = new Semaphore[5];

    public Table() {
        for (int i = 0; i < forks.length; i++) {
            forks[i] = new Semaphore(1);
        }
    }

    public void getFork(int id) {
        try {
            forks[id].acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void putFork(int id) {
        forks[id].release();
    }

    private final Semaphore waiter = new Semaphore(4);

    public void askWaiter() throws InterruptedException {
        waiter.acquire();
    }

    public void leaveTable() {
        waiter.release();
    }
}