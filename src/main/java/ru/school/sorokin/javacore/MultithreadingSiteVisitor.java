package ru.school.sorokin.javacore;

import java.util.ArrayList;
import java.util.List;

public class MultithreadingSiteVisitor {

    private SiteVisitCounter siteVisitCounter;
    private List<Thread> threads = new ArrayList<>();
    private long start;
    private long end;

    public MultithreadingSiteVisitor(SiteVisitCounter siteVisitCounter) {
        this.siteVisitCounter = siteVisitCounter;
    }

    public void visitMultithread(int numOfThreads) {
        start = System.currentTimeMillis();
        for (int i = 0; i < numOfThreads; i++) {
            Thread thread = new Thread(() ->
            {
                siteVisitCounter.incrementVisitCounter();
            });
            threads.add(thread);
            thread.start();
        }
    }

    public void waitUntilAllVisited() throws InterruptedException {
        for (Thread thread : threads) {
            thread.join();
        }
        end = System.currentTimeMillis() - start;
    }

    public void getTotalTimeOfHandling() {
        System.out.println(end);
    }
}
