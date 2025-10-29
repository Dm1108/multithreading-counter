package ru.school.sorokin.javacore;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockCounter implements SiteVisitCounter {

    private int counter = 0;
    private final ReentrantLock lock = new ReentrantLock();
    private static final int TIME_TO_SLEEP = 100;

    @Override
    public void incrementVisitCounter() {
        lock.lock();
        try {
            counter++;
            try {
                Thread.sleep(TIME_TO_SLEEP);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int getVisitCounter() {
        lock.lock();
        try {
            return counter;
        } finally {
            lock.unlock();
        }
    }
}
