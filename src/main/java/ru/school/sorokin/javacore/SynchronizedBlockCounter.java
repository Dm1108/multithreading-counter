package ru.school.sorokin.javacore;

public class SynchronizedBlockCounter implements SiteVisitCounter {

    private Integer counter = 0;
    private final Object monitor = new Object();
    private static final int TIME_TO_SLEEP = 100;

    @Override
    public void incrementVisitCounter() {
        synchronized (monitor) {
            counter++;
            try {
                Thread.sleep(TIME_TO_SLEEP);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override
    public int getVisitCounter() {
        return counter;
    }
}


