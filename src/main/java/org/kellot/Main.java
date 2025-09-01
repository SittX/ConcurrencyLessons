package org.kellot;

public class Main {
    public static void main(String[] args) throws InterruptedException {
//        Thread daemonThread = new Thread(new DaemonThread());
//        daemonThread.setDaemon(true);
//        daemonThread.start();

        Thread anotherCustomThread = new Thread(new AnotherCustomThread());

        Thread customThread = new Thread(new CustomThread());
        customThread.setPriority(Thread.MAX_PRIORITY);

        Thread exampleThread = new ExampleThread();
        exampleThread.setPriority(Thread.MIN_PRIORITY);

        anotherCustomThread.start();
        customThread.start();
        exampleThread.start();

        anotherCustomThread.join();
        customThread.join();
        exampleThread.join();

        System.out.println("Main Thread execution");
    }
}

class DaemonThread implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.printf("Daemon Thread count : %d%n", i);
        }
    }
}

class CustomThread implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(i);
        }
    }
}

class ExampleThread extends Thread{
    @Override
    public void run(){
        for (int i = 0; i < 5; i++) {
            System.out.printf("Value in example thread %d%n", i);
        }
    }
}

class AnotherCustomThread implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.printf("Another Thread : %d%n", i);
        }
    }
}