package ru.school.sorokin.javacore;

public class Main {

    private static final int TRIES_TEN = 10;
    private static final int TRIES_HUNDRED = 100;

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

        atomicVisitor.visitMultithread(TRIES_HUNDRED);
        atomicVisitor.waitUntilAllVisited();

        reentrantLockVisitor.visitMultithread(TRIES_HUNDRED);
        reentrantLockVisitor.waitUntilAllVisited();
        synchronizedBlockVisitor.visitMultithread(TRIES_HUNDRED);
        synchronizedBlockVisitor.waitUntilAllVisited();
        unsynchronizedVisitor.visitMultithread(TRIES_HUNDRED);
        unsynchronizedVisitor.waitUntilAllVisited();
        volatileVisitor.visitMultithread(TRIES_HUNDRED);
        volatileVisitor.waitUntilAllVisited();

        System.out.println("Счётчик для AtomicInteger: " + atomicCounter.getVisitCounter());
        System.out.println("Счётчик для ReentrantLock: " + reentrantLockCounter.getVisitCounter());
        System.out.println("Счётчик для SynchronizedBlock: " + synchronizedBlockCounter.getVisitCounter());
        System.out.println("Счётчик для Unsynchronized: " + unsynchronizedCounter.getVisitCounter());
        System.out.println("Счётчик для volastile: " + volatileCounter.getVisitCounter());

        System.out.println("Время для AtomicInteger: " + atomicVisitor.getTotalTimeOfHandling());
        // Скорость - быстрая, т.к. нет блокировок и использует атомарные операции, счетчики всегда получались
        // корректные. Время выполнения операции в зависимости от количества потоков(10 или 100)
        // почти не увеличилось(+ 1 мс)
        System.out.println("Время для ReentrantLock: " + reentrantLockVisitor.getTotalTimeOfHandling());
        // Скорость - медленная, т.к. есть блокировки, которые замедляют время выполнение задач. Счетчик был корректным.
        //Обеспечивает безопасность и последовательность доступа к ресурсам
        System.out.println("Время для SynchronizedBlock: " + synchronizedBlockVisitor.getTotalTimeOfHandling());
        //Скорость - большая, почти такая же как и у ReentrantLock, т.к. есть блокировки для обеспечения
        //последовательности выполнения задач. Корректность - количество счётчиков было всегда корректным.
        System.out.println("Время для unsynchronized: " + unsynchronizedVisitor.getTotalTimeOfHandling());
        //Скорость - быстрая, т.к. врем не тратилось на блокировки и синхронизацию. Счётчики были всегда корректны,
        // несмотря на отсутствие синхронизации.
        System.out.println("Время для volatile: " + volatileVisitor.getTotalTimeOfHandling());
        //Скорость - на уровне AtomicInteger и Unsynchronized. Корректность - счетчики всегда приходили корректные,
        //несмотря на то, что volatile обеспечивает видимость, а не атомарность операции инкремента.

    }
}
