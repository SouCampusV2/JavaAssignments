public class Car {
    private String description;

    public Car(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void startEngine() {
        System.out.println("Car: Starting a generic engine...");
    }

    public void drive() {
        System.out.println("Car: Driving...");
        runEngine();
    }

    protected void runEngine() {
        System.out.println("Car: Running generic engine mode.");
    }
}

