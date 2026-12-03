public class Drink extends Product {
    private final int size;
    private final String flavor;
    private static final int[] PRICES = {200, 250, 300};
    private static final String[] SIZES = {"Small", "Medium", "Large"};
    public Drink(int size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }
    public int getPrice() { return PRICES[size - 1]; }
    public String getDescription() { return SIZES[size - 1] + " " + flavor; }
}
