package ru.school.sorokin.javacore;

public class VolatileCounter implements SiteVisitCounter {

    private static volatile int counter;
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
        System.out.println("Счётчик для volatile: " + counter);
    }
}
