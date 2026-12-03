import java.util.ArrayList;

public class Order {
    private final ArrayList<Product> products = new ArrayList<>();
    public void addProduct(Product product) { products.add(product); }
    public boolean isEmpty() { return products.isEmpty(); }
    public int getTotal() {
        int total = 0;
        for (Product product : products) total += product.getPrice();
        return total;
    }
    public String getDetails() {
        StringBuilder text = new StringBuilder("===== PIZZA-LICIOUS ORDER =====\n");
        if (isEmpty()) text.append("No items yet.\n");
        for (Product product : products) {
            text.append(product.getDescription()).append("\n    Price: ")
                .append(Product.money(product.getPrice())).append("\n");
        }
        return text.append("TOTAL: ").append(Product.money(getTotal())).append("\n").toString();
    }
}
