import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 08: Challenge 8 (Inheritance) ===");
        System.out.println();

        demo1_employees();
        System.out.println();

        demo2_pondModel();
        System.out.println();

        System.out.println("=== End ===");
    }

    // ---------- 1) Employees ----------

    private static void demo1_employees() {
        System.out.println("1) Employees (inheritance demo)");

        SalariedEmployee liisi = new SalariedEmployee("Liisi", 1995, "E001", 2020, 36_000.0);
        HourlyEmployee priit = new HourlyEmployee("Priit", 1990, "E002", 2021, 12.5);

        priit.setHoursWorked(45); // overtime example

        System.out.println("liisi: " + liisi);
        System.out.println("priit: " + priit);
        System.out.println();

        System.out.println("liisi age = " + liisi.getAge());
        System.out.println("priit age = " + priit.getAge());
        System.out.println();

        System.out.println("liisi collectPay = " + liisi.collectPay());
        System.out.println("priit collectPay = " + priit.collectPay());
        System.out.println();

        liisi.retire();
        System.out.println("liisi retired = " + liisi.isRetired());
        System.out.println("liisi collectPay after retire = " + liisi.collectPay());
        System.out.println();

        System.out.println("priit getDoublePay = " + priit.getDoublePay());
    }

    // ---------- 2) Pond model ----------

    private static void demo2_pondModel() {
        System.out.println("2) Pond model (Stone -> Weed -> Fish)");

        // простая "карта": координаты условные, типа сетка 0..4
        List<Stone> objects = new ArrayList<>();

        // stones
        objects.add(new Stone(0, 0));
        objects.add(new Stone(2, 2));

        // weeds
        objects.add(new Weed(1, 1));
        objects.add(new Weed(3, 3));

        // fishes
        objects.add(new Fish(4, 0));
        objects.add(new Fish(0, 4));

        printPond(objects);

        Random rnd = new Random(123); // чтобы поведение было повторяемым
        int ticks = 6;
        for (int t = 1; t <= ticks; t++) {
            System.out.println();
            System.out.println("--- tick " + t + " ---");

            // lifecycle for living objects: weeds and fishes
            for (Stone s : objects) {
                if (s instanceof Weed) {
                    Weed w = (Weed) s;
                    // 50% шанс расти
                    if (rnd.nextBoolean()) {
                        w.grow();
                    }
                    // 10% шанс умереть
                    if (rnd.nextInt(10) == 0) {
                        w.die();
                    }
                }
            }

            // move fishes, but don't move into stone/weed
            for (Stone s : objects) {
                if (s instanceof Fish) {
                    Fish f = (Fish) s;

                    int dx = rnd.nextInt(3) - 1; // -1,0,1
                    int dy = rnd.nextInt(3) - 1;

                    int newX = f.getX() + dx;
                    int newY = f.getY() + dy;

                    // маленькая валидация границ (0..4)
                    if (newX < 0) newX = 0;
                    if (newX > 4) newX = 4;
                    if (newY < 0) newY = 0;
                    if (newY > 4) newY = 4;

                    if (isOccupiedByStoneOrWeed(objects, newX, newY)) {
                        System.out.println("Fish at (" + f.getX() + "," + f.getY() + ") wants to move to (" +
                                newX + "," + newY + ") but it's occupied. Staying.");
                    } else {
                        f.moveTo(newX, newY);
                    }
                }
            }

            printPond(objects);
        }
    }

    private static boolean isOccupiedByStoneOrWeed(List<Stone> objects, int x, int y) {
        for (Stone s : objects) {
            if (s.getX() == x && s.getY() == y) {
                // Fish can share with fish, but not with Weed or Stone
                if (s instanceof Fish) {
                    continue;
                }
                // Weed counts even if it's dead? я решил: мёртвая трава уже не мешает
                if (s instanceof Weed) {
                    Weed w = (Weed) s;
                    if (!w.isAlive()) {
                        continue;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private static void printPond(List<Stone> objects) {
        System.out.println("Pond objects:");
        for (Stone s : objects) {
            System.out.println("- " + s);
        }
    }
}
