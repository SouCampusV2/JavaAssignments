import java.util.ArrayList;
import java.util.List;

public class Meal {
    private String mealName;
    private Item side;
    private Item drink;
    private Burger burger;

    public Meal(String mealName) {
        this.mealName = mealName;
        this.side = new Item("Fries", "SIDE", 2.5);
        this.drink = new Item("Cola", "DRINK", 1.5);
        this.burger = new Burger("Classic Burger", 6.0);
    }

    public void addBurgerToppings(String... toppings) {
        burger.addToppings(toppings);
    }

    public double getTotalPrice() {
        return side.getPrice() + drink.getPrice() + burger.getTotalPrice();
    }

    @Override
    public String toString() {
        return "Meal{" +
                "mealName='" + mealName + '\'' +
                ", burger=" + burger +
                ", side=" + side +
                ", drink=" + drink +
                ", total=" + getTotalPrice() +
                '}';
    }

    // Base nested item type
    private static class Item {
        protected String name;
        protected String type;
        protected double price;

        public Item(String name, String type, double price) {
            this.name = name;
            this.type = type;
            this.price = price;
        }

        @Override
        public String toString() {
            return type + ": " + name + " (" + price + " euro)";
        }

        public double getPrice() {
            return price;
        }
    }

    // Inner class Burger (specialized Item + toppings)
    private class Burger extends Item {
        private List<Item> toppings = new ArrayList<>();

        public Burger(String name, double price) {
            super(name, "BURGER", price);
        }

        public void addToppings(String... toppings) {
            for (String t : toppings) {
                if (t == null || t.trim().isEmpty()) continue;
                Item topping = createToppingItem(t.trim());
                this.toppings.add(topping);
                System.out.println("Debug topping added: " + topping);
            }
        }

        private Item createToppingItem(String toppingName) {
            String normalized = toppingName.toLowerCase();
            double price;

            // some toppings free, some paid
            if ("lettuce".equals(normalized) || "tomato".equals(normalized) || "onion".equals(normalized)) {
                price = 0.0;
            } else if ("cheese".equals(normalized)) {
                price = 1.0;
            } else if ("bacon".equals(normalized)) {
                price = 1.5;
            } else {
                price = 0.7;
            }
            return new Item(toppingName, "TOPPING", price);
        }

        public double getTotalPrice() {
            double total = this.price;
            for (Item t : toppings) {
                total += t.price;
            }
            return total;
        }

        @Override
        public String toString() {
            return "BURGER: " + name + " (" + price + " euro)" +
                    ", toppings=" + toppings +
                    ", burgerTotal=" + getTotalPrice();
        }
    }
}

