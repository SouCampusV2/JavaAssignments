public class Electronics extends ProductForSale {
    private String marketingText;

    public Electronics(String type, double price, String description, String marketingText) {
        super(type, price, description);
        this.marketingText = marketingText;
    }

    @Override
    public void showDetails() {
        System.out.println(marketingText + " The price of the piece is " + getPrice() +
                " euro. " + getDescription());
    }
}

