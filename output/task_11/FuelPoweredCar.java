public class FuelPoweredCar extends Car {
    public FuelPoweredCar(String description) {
        super(description);
    }

    @Override
    public void startEngine() {
        System.out.println("FuelPoweredCar: Ignition ON, fuel injection started.");
    }

    @Override
    public void drive() {
        System.out.println("FuelPoweredCar: Driving with gearbox and combustion engine.");
        runEngine();
    }

    @Override
    protected void runEngine() {
        System.out.println("FuelPoweredCar: Engine running on petrol/diesel.");
    }
}

