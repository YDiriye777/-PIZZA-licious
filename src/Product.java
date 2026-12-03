public abstract class Product {
    public abstract int getPrice(); // Prices in cents avoid rounding errors.
    public abstract String getDescription();
    public static String money(int cents) {
        return String.format(java.util.Locale.US, "$%.2f", cents / 100.0);
    }
}
