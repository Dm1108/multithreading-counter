package ru.school.sorokin.javacore;

public class UnsynchronizedCounter implements SiteVisitCounter {

    private static int counter = 0;
    private static final int TIME_TO_SLEEP = 100;

    @Override
    public void incrementVisitCounter() {
        counter++;
        try {
            Thread.sleep(TIME_TO_SLEEP);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void getVisitCounter() {
        System.out.println("Счётчик для unsyncronized: " + counter);
    }
}
