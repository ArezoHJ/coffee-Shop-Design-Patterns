package singleton;

public final class AppConfig {
    private final String shopName = "Coffee Shop";
    private final String currency = "USD";
    private final double taxRate = 0.08;

    private AppConfig() {
    }

    private static class InstanceHolder {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    public static AppConfig getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public void displaySettings() {
        System.out.println("Shop: " + shopName);
        System.out.println("Currency: " + currency);
        System.out.println("Tax rate: " + (taxRate * 100) + "%");
    }
}
