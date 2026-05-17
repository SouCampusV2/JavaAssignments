public class ElectricCar extends Car {
    public ElectricCar(String description) {
        super(description);
    }

    @Override
    public void startEngine() {
        System.out.println("ElectricCar: System ON, inverter active.");
    }

    @Override
    public void drive() {
        System.out.println("ElectricCar: Smooth silent drive.");
        runEngine();
    }

    @Override
    protected void runEngine() {
        System.out.println("ElectricCar: Motor is drawing power from battery.");
    }
}

