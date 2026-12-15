package at.htlleonding.threads;

/** Step 10: two polite diners and one spoon. Both keep handing it over, nobody eats. */
public class Livelock {

    static class Spoon {
        private volatile Diner mOwner;

        Spoon(Diner owner) { mOwner = owner; }

        Diner getOwner() { return mOwner; }

        synchronized void setOwner(Diner owner) { mOwner = owner; }

        synchronized void use() {
            System.out.println(mOwner.mName + " has eaten");
        }
    }

    static class Diner {
        private final String mName;
        private boolean mHungry = true;

        Diner(String name) { mName = name; }

        void eatWith(Spoon spoon, Diner partner, int maxAttempts) {
            int attempts = 0;
            while (mHungry && attempts < maxAttempts) {
                attempts++;
                if (spoon.getOwner() != this) {           // not my turn
                    Thread.onSpinWait();
                    continue;
                }
                if (partner.mHungry) {                    // being polite: hand it over
                    System.out.println(mName + ": you first, " + partner.mName);
                    spoon.setOwner(partner);
                    continue;
                }
                spoon.use();                              // never reached while both are hungry
                mHungry = false;
                spoon.setOwner(partner);
            }
            if (mHungry) {
                System.out.println(mName + " gave up after " + attempts + " attempts, still hungry");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Diner ada = new Diner("Ada");
        Diner grace = new Diner("Grace");
        Spoon spoon = new Spoon(ada);

        Thread t1 = new Thread(() -> ada.eatWith(spoon, grace, 6), "ada");
        Thread t2 = new Thread(() -> grace.eatWith(spoon, ada, 6), "grace");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("livelock: both threads were busy the whole time and nothing happened");
    }
}
