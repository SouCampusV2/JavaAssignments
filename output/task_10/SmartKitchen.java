public class SmartKitchen {
    private Refrigerator refrigerator;
    private DishWasher dishWasher;
    private CoffeeMaker coffeeMaker;

    public SmartKitchen() {
        this.refrigerator = new Refrigerator();
        this.dishWasher = new DishWasher();
        this.coffeeMaker = new CoffeeMaker();
    }

    public Refrigerator getRefrigerator() {
        return refrigerator;
    }

    public DishWasher getDishWasher() {
        return dishWasher;
    }

    public CoffeeMaker getCoffeeMaker() {
        return coffeeMaker;
    }

    public void addWater() {
        System.out.println("Debug kitchen: addWater() called");
        coffeeMaker.setHasWorkToDo(true);
    }

    public void pourMilk() {
        System.out.println("Debug kitchen: pourMilk() called");
        refrigerator.setHasWorkToDo(true);
    }

    public void loadDishwasher() {
        System.out.println("Debug kitchen: loadDishwasher() called");
        dishWasher.setHasWorkToDo(true);
    }

    public void setKitchenState(boolean fridgeWork, boolean dishwasherWork, boolean coffeeWork) {
        System.out.println("Debug kitchen: setKitchenState(fridge=" + fridgeWork +
                ", dishwasher=" + dishwasherWork + ", coffee=" + coffeeWork + ")");
        refrigerator.setHasWorkToDo(fridgeWork);
        dishWasher.setHasWorkToDo(dishwasherWork);
        coffeeMaker.setHasWorkToDo(coffeeWork);
    }

    public void doKitchenWork() {
        System.out.println("Debug kitchen: doKitchenWork()");
        refrigerator.orderFood();
        dishWasher.doDishes();
        coffeeMaker.brewCoffee();
    }
}

