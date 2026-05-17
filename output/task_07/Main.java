import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 07: Challenge 7 (Static) ===");
        System.out.println();

        demo1_carpet();
        System.out.println();

        demo2_complex();
        System.out.println();

        demo3_busStops();
        System.out.println();

        System.out.println("=== End ===");
    }

    // 1) Carpet cost calculator
    private static void demo1_carpet() {
        System.out.println("1) Carpet cost calculator");

        Carpet.squareMeterCost = 8.0;
        Carpet c1 = new Carpet(12, 10);
        Carpet c2 = new Carpet(3.5, 4.2);
        Carpet c3 = new Carpet(-5, 2); // invalid -> becomes 0

        printCarpet("c1", c1);
        printCarpet("c2", c2);
        printCarpet("c3", c3);

        System.out.println("Debug: squareMeterCost = " + Carpet.squareMeterCost);
    }

    private static void printCarpet(String label, Carpet carpet) {
        System.out.println(label + ": width=" + carpet.getWidth() + ", length=" + carpet.getLength() +
                ", area=" + carpet.getArea() + ", totalCost=" + carpet.getTotalCost());
    }

    // 2) Complex number operations
    private static void demo2_complex() {
        System.out.println("2) Complex number operations");

        ComplexNumber n1 = new ComplexNumber(5, 3);
        ComplexNumber n2 = new ComplexNumber(4, 2);

        ComplexNumber sum = ComplexNumber.addNumbers(n1, n2);
        ComplexNumber sub = ComplexNumber.subtractNumbers(n1, n2);

        System.out.println("n1 = " + n1);
        System.out.println("n2 = " + n2);
        System.out.println("sum (static) = " + sum);
        System.out.println("sub (static) = " + sub);

        // instance add/subtract (mutates object)
        ComplexNumber n3 = new ComplexNumber(3, 1);
        System.out.println("n3 start = " + n3);
        n3.add(-1, 2);
        System.out.println("n3 after add(-1,2) => " + n3);
        n3.subtract(2, 3);
        System.out.println("n3 after subtract(2,3) => " + n3);
    }

    // 3) Bus stops
    private static void demo3_busStops() {
        System.out.println("3) Bus stops (distance + same area)");

        String path = "output/task_07/stops.txt";

        System.out.println("Reading bus stops data...");
        List<BusStop> all = readBusStops(path);
        System.out.println("Debug: loaded stops = " + all.size());

        if (all.size() < 2) {
            System.out.println("Not enough stops. Check file: " + path);
            return;
        }

        System.out.println("Calculating distances between bus stops...");
        System.out.println("Checking if bus stops are in the same area...");

        Random rnd = new Random();
        for (int i = 0; i < 4; i++) {
            BusStop a = all.get(rnd.nextInt(all.size()));
            BusStop b = all.get(rnd.nextInt(all.size()));

            double distKm = BusStop.getDistance(a, b);
            boolean sameArea = BusStop.isSameArea(a, b);

            System.out.println("Distance between " + a.getName() + " in " + a.getArea() +
                    " and " + b.getName() + " in " + b.getArea() +
                    " is " + format1(distKm) + " km" +
                    " Are they in the same area? " + sameArea);
        }
    }

    // CSV format: id,name,lat,lon,area
    private static List<BusStop> readBusStops(String path) {
        List<BusStop> stops = new ArrayList<>();
        File file = new File(path);

        try (Scanner scanner = new Scanner(file, "UTF-8")) {
            // Если консоль не в UTF-8, символы типа õ/ä/ö/ü могут отображаться криво.
            // Но данные внутри файла мы читаем корректно (UTF-8).
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.length() == 0) continue;
                if (line.startsWith("#")) continue;

                String[] parts = line.split(",", -1);
                if (parts.length < 5) {
                    System.out.println("Debug: bad stop line: " + line);
                    continue;
                }

                String id = parts[0].trim();
                String name = parts[1].trim();
                double lat = safeParseDouble(parts[2]);
                double lon = safeParseDouble(parts[3]);
                String area = parts[4].trim();

                BusStop stop = new BusStop(id, name, lat, lon, area);
                stops.add(stop);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Debug: file not found: " + path);
        }

        return stops;
    }

    private static double safeParseDouble(String s) {
        try {
            return Double.parseDouble(s.trim());
        } catch (Exception ex) {
            return 0.0;
        }
    }

    private static String format1(double value) {
        long scaled = (long) (value * 10.0 + 0.5);
        long intPart = scaled / 10;
        long frac = scaled % 10;
        return intPart + "." + frac;
    }
}
