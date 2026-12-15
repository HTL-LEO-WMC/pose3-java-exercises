package at.htlleonding.threads;

/** Extension 4: a lazy, thread-safe singleton with the holder idiom. */
public class Config {
    private static class Holder {
        static final Config INSTANCE = new Config();
    }

    private Config() {
        System.out.println("Config created by " + Thread.currentThread().getName());
    }

    public static Config get() {
        return Holder.INSTANCE;                 // class initialisation is thread-safe by the JVM
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[20];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(Config::get, "t-" + i);
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
        System.out.println("same instance everywhere: " + (Config.get() == Config.get()));
    }
}
