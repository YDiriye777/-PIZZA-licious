import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final String[] MEATS = {"Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"};
    private static final String[] CHEESES = {"Mozzarella", "Parmesan", "Ricotta", "Goat cheese", "Feta"};
    private static final String[] REGULAR = {"Onions", "Mushrooms", "Bell peppers", "Olives", "Tomatoes", "Spinach", "Basil", "Pineapple", "Anchovies"};
    private static final String[] SAUCES = {"Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo", "Olive oil"};

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== PIZZA-LICIOUS =====\n1) New Order\n0) Exit");
            if (readChoice(0, 1) == 0) break;
            orderScreen();
        }
        System.out.println("Thank you!");
    }
    private static void orderScreen() {
        Order order = new Order();
        while (true) {
            System.out.println("\n" + order.getDetails());
            System.out.println("1) Add Pizza\n2) Add Drink\n3) Add Garlic Knots\n4) Checkout\n0) Cancel Order");
            switch (readChoice(0, 4)) {
                case 1: order.addProduct(createPizza()); break;
                case 2: order.addProduct(createDrink()); break;
                case 3: order.addProduct(new GarlicKnots()); break;
                case 4: if (checkout(order)) return; break;
                case 0: System.out.println("Order canceled."); return;
            }
        }
    }
    private static Pizza createPizza() {
        String crust = pick("Select crust", new String[]{"Thin", "Regular", "Thick", "Cauliflower"});
        int size = menu("Select size", new String[]{"8-inch ($8.50)", "12-inch ($12.00)", "16-inch ($16.50)"}, false);
        Pizza pizza = new Pizza(crust, size, false);
        addToppings(pizza, "Meats", MEATS, 100 * size, 50 * size);
        addToppings(pizza, "Cheeses", CHEESES, 75 * size, 30 * size);
        addToppings(pizza, "Regular toppings", REGULAR, 0, 0);
        addToppings(pizza, "Sauces", SAUCES, 0, 0);
        addToppings(pizza, "Included sides", new String[]{"Red pepper", "Parmesan"}, 0, 0);
        System.out.println("Stuffed crust? 1) Yes 0) No");
        pizza.setStuffed(readChoice(0, 1) == 1);
        return pizza;
    }
    private static void addToppings(Pizza pizza, String title, String[] options, int price, int extraPrice) {
        boolean[] selected = new boolean[options.length];
        while (true) {
            int choice = menu(title + " (" + Product.money(price) + ", extra " + Product.money(extraPrice) + ")", options, true);
            if (choice == 0) return;
            if (selected[choice - 1]) {
                System.out.println("Already selected. Choose another or 0 to finish.");
                continue;
            }
            selected[choice - 1] = true;
            String name = options[choice - 1];
            pizza.addTopping(name, price);
            System.out.println("Extra " + name + "? 1) Yes 0) No");
            if (readChoice(0, 1) == 1) pizza.addTopping("Extra " + name, extraPrice);
        }
    }
    private static Drink createDrink() {
        int size = menu("Drink size", new String[]{"Small ($2.00)", "Medium ($2.50)", "Large ($3.00)"}, false);
        String flavor = pick("Drink flavor", new String[]{"Cola", "Lemon-lime", "Water", "Orange soda"});
        return new Drink(size, flavor);
    }
    private static boolean checkout(Order order) {
        if (order.isEmpty()) {
            System.out.println("Add at least one item before checkout.");
            return false;
        }
        System.out.println(order.getDetails());
        System.out.println("1) Confirm\n0) Cancel Order");
        if (readChoice(0, 1) == 0) {
            System.out.println("Order canceled.");
            return true;
        }
        try {
            System.out.println("Receipt saved: " + ReceiptWriter.save(order));
            return true;
        } catch (IOException e) {
            System.out.println("Could not save receipt. Please try again: " + e.getMessage());
            return false;
        }
    }
    private static String pick(String title, String[] options) {
        return options[menu(title, options, false) - 1];
    }
    private static int menu(String title, String[] options, boolean allowDone) {
        System.out.println("\n" + title);
        for (int i = 0; i < options.length; i++) System.out.println((i + 1) + ") " + options[i]);
        if (allowDone) System.out.println("0) Done");
        return readChoice(allowDone ? 0 : 1, options.length);
    }
    private static int readChoice(int min, int max) {
        while (true) {
            System.out.print("Enter choice: ");
            try {
                int choice = Integer.parseInt(input.nextLine().trim());
                if (choice >= min && choice <= max) return choice;
            } catch (NumberFormatException e) {
                // Invalid text is handled by asking again.
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }
}
