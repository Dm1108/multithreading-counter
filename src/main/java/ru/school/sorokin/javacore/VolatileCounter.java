package ru.school.sorokin.javacore;

public class VolatileCounter implements SiteVisitCounter {

    private volatile int counter;
    private static final int TIME_TO_SLEEP = 100;

    @Override
    public void incrementVisitCounter() {
        counter++;
        try {
            Thread.sleep(TIME_TO_SLEEP);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public int getVisitCounter() {
        return counter;
    }
}
