package ru.school.sorokin.javacore;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerCounter implements SiteVisitCounter {

    private static AtomicInteger atomicInteger = new AtomicInteger(0);
    private static final int TIME_TO_SLEEP = 100;

    @Override
    public void incrementVisitCounter() {
        atomicInteger.incrementAndGet();
        try {
            Thread.sleep(TIME_TO_SLEEP);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void getVisitCounter() {
        System.out.println("Счётчик для AtomicInteger: " + atomicInteger.get());
    }
}
