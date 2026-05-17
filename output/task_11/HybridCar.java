public class HybridCar extends Car {
    public HybridCar(String description) {
        super(description);
    }

    @Override
    public void startEngine() {
        System.out.println("HybridCar: Starting electric system, checking fuel engine.");
    }

    @Override
    public void drive() {
        System.out.println("HybridCar: Driving in mixed mode.");
        runEngine();
    }

    @Override
    protected void runEngine() {
        System.out.println("HybridCar: Switching between electric and fuel engine.");
    }
}

