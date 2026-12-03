import java.util.ArrayList;

public class Pizza extends Product {
    private final String crust;
    private final int size;
    private boolean stuffed;
    private final ArrayList<Topping> toppings = new ArrayList<>();
    private static final int[] BASE = {850, 1200, 1650};
    private static final String[] SIZES = {"8-inch", "12-inch", "16-inch"};

    public Pizza(String crust, int size, boolean stuffed) {
        this.crust = crust;
        this.size = size;
        this.stuffed = stuffed;
    }
    public void setStuffed(boolean stuffed) { this.stuffed = stuffed; }
    public void addTopping(String name, int price) {
        toppings.add(new Topping(name, price));
    }
    public int getPrice() {
        int total = BASE[size - 1];
        for (Topping topping : toppings) {
            total += topping.getPrice();
        }
        return total;
    }
    public String getDescription() {
        StringBuilder text = new StringBuilder(SIZES[size - 1] + " pizza, " + crust + " crust");
        if (stuffed) text.append(", stuffed crust");
        for (Topping topping : toppings) {
            text.append("\n    - ").append(topping.getName());
        }
        return text.toString();
    }
}
