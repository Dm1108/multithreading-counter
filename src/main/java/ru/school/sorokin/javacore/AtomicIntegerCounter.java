package ru.school.sorokin.javacore;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerCounter implements SiteVisitCounter {

    private AtomicInteger atomicInteger = new AtomicInteger(0);
    private static final int TIME_TO_SLEEP = 100;

    @Override
    public void incrementVisitCounter() {
        atomicInteger.incrementAndGet();
        try {
            Thread.sleep(TIME_TO_SLEEP);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public int getVisitCounter() {
        return atomicInteger.get();
    }
}
