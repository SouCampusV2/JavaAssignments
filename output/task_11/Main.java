import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 11: Challenge 11 (Polymorphism) ===");
        System.out.println();

        List<Car> cars = new ArrayList<>();
        cars.add(new FuelPoweredCar("Fuel car: 2.0L petrol"));
        cars.add(new ElectricCar("Electric car: 75kWh battery"));
        cars.add(new HybridCar("Hybrid car: 1.6L + battery"));

        for (Car car : cars) {
            System.out.println("Car description: " + car.getDescription());
            car.startEngine();
            car.drive(); // внутри drive() вызывается protected runEngine()
            System.out.println();
        }

        System.out.println("=== End ===");
    }
}
