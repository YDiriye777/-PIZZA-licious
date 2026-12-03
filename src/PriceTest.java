public class PriceTest {
    public static void main(String[] args) {
        Pizza pizza = new Pizza("Regular", 2, true);
        pizza.addTopping("Chicken", 200);
        pizza.addTopping("Extra Chicken", 100);
        pizza.addTopping("Mozzarella", 150);
        pizza.addTopping("Basil", 0);
        check(pizza.getPrice(), 1650);
        Order order = new Order();
        check(order.getTotal(), 0);
        order.addProduct(pizza);
        order.addProduct(new Drink(2, "Cola"));
        order.addProduct(new GarlicKnots());
        check(order.getTotal(), 2050);
        for (int i = 1; i <= 3; i++) {
            check(new Pizza("Thin", i, false).getPrice(), new int[]{850,1200,1650}[i-1]);
            check(new Drink(i, "Water").getPrice(), new int[]{200,250,300}[i-1]);
        }
        System.out.println("All price tests passed.");
    }
    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError("Expected " + expected + ", got " + actual);
    }
}
