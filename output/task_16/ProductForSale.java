public abstract class ProductForSale {
    private String type;
    private double price;
    private String description;

    public ProductForSale(String type, double price, String description) {
        this.type = type;
        this.price = price;
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public double getSalesPrice(int quantity) {
        return quantity * price;
    }

    public void printPricedItem(int quantity) {
        double lineTotal = getSalesPrice(quantity);
        System.out.println(quantity + " items at " + price + " euro each (type: " + type +
                ", description: " + description + ") line total: " + lineTotal + " euro");
    }

    public abstract void showDetails();
}

