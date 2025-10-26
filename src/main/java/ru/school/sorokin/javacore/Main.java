package ru.school.sorokin.javacore;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        SiteVisitCounter atomicCounter = new AtomicIntegerCounter();
        SiteVisitCounter reentrantLockCounter = new ReentrantLockCounter();
        SiteVisitCounter synchronizedBlockCounter = new SynchronizedBlockCounter();
        SiteVisitCounter unsynchronizedCounter = new UnsynchronizedCounter();
        SiteVisitCounter volatileCounter = new VolatileCounter();

        MultithreadingSiteVisitor atomicVisitor = new MultithreadingSiteVisitor(atomicCounter);
        MultithreadingSiteVisitor reentrantLockVisitor = new MultithreadingSiteVisitor(reentrantLockCounter);
        MultithreadingSiteVisitor synchronizedBlockVisitor = new MultithreadingSiteVisitor(synchronizedBlockCounter);
        MultithreadingSiteVisitor unsynchronizedVisitor = new MultithreadingSiteVisitor(unsynchronizedCounter);
        MultithreadingSiteVisitor volatileVisitor = new MultithreadingSiteVisitor(volatileCounter);

        atomicVisitor.visitMultithread(10);
        atomicVisitor.waitUntilAllVisited();
        reentrantLockVisitor.visitMultithread(10);
        reentrantLockVisitor.waitUntilAllVisited();
        synchronizedBlockVisitor.visitMultithread(10);
        synchronizedBlockVisitor.waitUntilAllVisited();
        unsynchronizedVisitor.visitMultithread(10);
        unsynchronizedVisitor.waitUntilAllVisited();
        volatileVisitor.visitMultithread(10);
        volatileVisitor.waitUntilAllVisited();

        atomicCounter.getVisitCounter();
        reentrantLockCounter.getVisitCounter();
        synchronizedBlockCounter.getVisitCounter();
        unsynchronizedCounter.getVisitCounter();
        volatileCounter.getVisitCounter();

        System.out.print("Время для AtomicInteger: ");
        atomicVisitor.getTotalTimeOfHandling();
        System.out.print("Время для ReentrantLock: ");
        reentrantLockVisitor.getTotalTimeOfHandling();
        System.out.print("Время для SynchronizedBlock: ");
        synchronizedBlockVisitor.getTotalTimeOfHandling();
        System.out.print("Время для unsynchronized: ");
        unsynchronizedVisitor.getTotalTimeOfHandling();
        System.out.print("Время для volatile: ");
        volatileVisitor.getTotalTimeOfHandling();
    }
}
