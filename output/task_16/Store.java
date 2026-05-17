import java.util.ArrayList;
import java.util.List;

public class Store {

    private List<ProductForSale> products = new ArrayList<>();
    private List<OrderItem> order = new ArrayList<>();

    public static void main(String[] args) {
        Store store = new Store();
        store.seedProducts();

        System.out.println("=== Task 16: Challenge 16 (Abstract classes) ===");
        System.out.println();

        System.out.println("Available products:");
        store.displayProducts();

        // Order 1 demo
        System.out.println();
        System.out.println("Order 1");
        store.clearOrder();
        store.addItemToOrder("laptop", 2);
        store.addItemToOrder("desktop", 1);
        store.printOrderReceipt();

        // Order 2 demo
        System.out.println();
        System.out.println("Order 2");
        store.clearOrder();
        store.addItemToOrder("chair", 5);
        store.addItemToOrder("desktop", 1);
        store.addItemToOrder("desk", 1);
        store.printOrderReceipt();

        System.out.println();
        System.out.println("=== End ===");
    }

    private void seedProducts() {
        products.add(new Electronics("desktop", 700.0, "Desktop Computer", "This desktop is a modern computer"));
        products.add(new Electronics("laptop", 900.0, "Laptop", "This laptop is a modern computer"));
        products.add(new Furniture("desk", 100.0, "Computer Desk", "This desk was manufactured in Estonia"));
        products.add(new Furniture("chair", 200.0, "Reading Chair", "This chair was manufactured in Estonia"));
    }

    public void displayProducts() {
        for (ProductForSale product : products) {
            product.showDetails();
        }
    }

    public void addItemToOrder(String productType, int quantity) {
        if (quantity <= 0) {
            System.out.println("Debug add order: skip non-positive quantity " + quantity);
            return;
        }

        ProductForSale found = findByType(productType);
        if (found == null) {
            System.out.println("Debug add order: product not found type=" + productType);
            return;
        }

        order.add(new OrderItem(quantity, found));
        System.out.println("Debug add order: added " + quantity + " x " + found.getType());
    }

    public void clearOrder() {
        order.clear();
    }

    public void printOrderReceipt() {
        double total = 0.0;

        for (OrderItem item : order) {
            item.getProduct().printPricedItem(item.getQuantity());
            total += item.getProduct().getSalesPrice(item.getQuantity());
        }

        System.out.println("Total sales: " + total + " euro.");
    }

    private ProductForSale findByType(String type) {
        for (ProductForSale p : products) {
            if (p.getType().equalsIgnoreCase(type)) {
                return p;
            }
        }
        return null;
    }
}
