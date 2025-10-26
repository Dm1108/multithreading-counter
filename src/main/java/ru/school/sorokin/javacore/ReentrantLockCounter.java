package ru.school.sorokin.javacore;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockCounter implements SiteVisitCounter {

    private static int counter = 0;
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
                throw new RuntimeException(e);
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void getVisitCounter() {
        lock.lock();
        try {
            System.out.println("Счётчик для ReentrantLock: " + counter);
        } finally {
            lock.unlock();
        }
    }
}
