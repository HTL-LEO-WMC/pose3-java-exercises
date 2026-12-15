package at.htlleonding.patterns.singleton;

// Singleton, eager: created when the JVM loads the class, thread-safe for free
public final class Config {

    private static final Config mMe = new Config();

    private final String mShopName = "Kaffeehaus Leonding";
    private final String mCurrency = "EUR";

    private Config() {
        System.out.println("Config created");
    }

    public static Config getMe() {
        return mMe;
    }

    public String getShopName() {
        return mShopName;
    }

    public String getCurrency() {
        return mCurrency;
    }
}
