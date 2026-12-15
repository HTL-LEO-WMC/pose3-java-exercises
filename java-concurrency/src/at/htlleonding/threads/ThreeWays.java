package at.htlleonding.threads;

/** Step 1: the three ways to create a thread, and the start() versus run() mistake. */
public class ThreeWays {

    // 1. extend Thread: rarely, it binds the task to the mechanism
    static class MyTask extends Thread {
        @Override
        public void run() {
            System.out.println("MyTask running in " + getName());
        }
    }

    // 2. implement Runnable: the task is a separate object
    static class MyWork implements Runnable {
        @Override
        public void run() {
            System.out.println("MyWork running in " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new MyTask();
        Thread t2 = new Thread(new MyWork(), "worker-2");
        Thread t3 = new Thread(() -> System.out.println("lambda running in " + Thread.currentThread().getName()), "worker-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        // the classic mistake: run() executes on the CURRENT thread, nothing concurrent happens
        new Thread(() -> System.out.println("run() called directly runs in " + Thread.currentThread().getName()), "never-started").run();

        System.out.println("main is done in " + Thread.currentThread().getName());
    }
}
