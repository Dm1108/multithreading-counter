package ru.school.sorokin.javacore;

public class SynchronizedBlockCounter implements SiteVisitCounter {

    private static Integer counter = 0;
    private static final Object monitor = new Object();
    private static final int TIME_TO_SLEEP = 100;

    @Override
    public void incrementVisitCounter() {
        synchronized (monitor) {
            counter++;
            try {
                Thread.sleep(TIME_TO_SLEEP);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void getVisitCounter() {
        System.out.println("Счётчик для synchronizedBlock: " + counter);
    }
}


