import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 15: Challenge 15 (LinkedList) ===");
        System.out.println("Demo with scripted input.");
        System.out.println();

        LinkedList<Place> itinerary = new LinkedList<>();
        addPlace(itinerary, new Place("Tallinn", 0));
        addPlace(itinerary, new Place("Parnu", 127));
        addPlace(itinerary, new Place("Viljandi", 147));
        addPlace(itinerary, new Place("Tartu", 179));
        addPlace(itinerary, new Place("Polva", 224));
        addPlace(itinerary, new Place("Voru", 246));

        // проверка дубля
        addPlace(itinerary, new Place("Tartu", 179));

        // scripted commands: list, forward x2, backward, menu, quit
        String fakeInput = ""
                + "L\n"
                + "F\n"
                + "F\n"
                + "B\n"
                + "M\n"
                + "Q\n";

        travel(itinerary, new Scanner(new ByteArrayInputStream(fakeInput.getBytes(StandardCharsets.UTF_8))));

        System.out.println();
        System.out.println("=== End ===");
    }

    public static void travelInteractive(LinkedList<Place> itinerary) {
        travel(itinerary, new Scanner(System.in));
    }

    private static boolean addPlace(LinkedList<Place> list, Place place) {
        ListIterator<Place> iterator = list.listIterator();

        while (iterator.hasNext()) {
            Place current = iterator.next();

            if (current.getName().equalsIgnoreCase(place.getName())) {
                System.out.println("Debug addPlace: duplicate skipped -> " + place);
                return false;
            }

            if (place.getDistanceFromStart() < current.getDistanceFromStart()) {
                iterator.previous();
                iterator.add(place);
                System.out.println("Debug addPlace: inserted -> " + place);
                return true;
            }
        }

        iterator.add(place);
        System.out.println("Debug addPlace: appended -> " + place);
        return true;
    }

    private static void travel(LinkedList<Place> itinerary, Scanner scanner) {
        if (itinerary.isEmpty()) {
            System.out.println("No places in itinerary.");
            return;
        }

        ListIterator<Place> iterator = itinerary.listIterator();
        boolean goingForward = true;
        boolean quit = false;

        printMenu();

        if (iterator.hasNext()) {
            System.out.println("Now visiting: " + iterator.next());
        }

        while (!quit) {
            System.out.print("Enter action: ");
            String action = scanner.nextLine().trim().toUpperCase();

            switch (action) {
                case "F":
                    if (!goingForward) {
                        // компенсация направления
                        if (iterator.hasNext()) {
                            iterator.next();
                        }
                        goingForward = true;
                    }

                    if (iterator.hasNext()) {
                        System.out.println("Now visiting: " + iterator.next());
                    } else {
                        System.out.println("Reached end of itinerary.");
                    }
                    break;

                case "B":
                    if (goingForward) {
                        // компенсация направления
                        if (iterator.hasPrevious()) {
                            iterator.previous();
                        }
                        goingForward = false;
                    }

                    if (iterator.hasPrevious()) {
                        System.out.println("Now visiting: " + iterator.previous());
                    } else {
                        System.out.println("At the start of itinerary.");
                    }
                    break;

                case "L":
                    printPlaces(itinerary);
                    break;

                case "M":
                    printMenu();
                    break;

                case "Q":
                    quit = true;
                    System.out.println("Quit travel.");
                    break;

                default:
                    System.out.println("Unknown action: " + action);
                    break;
            }
        }
    }

    private static void printPlaces(LinkedList<Place> itinerary) {
        System.out.println("Places:");
        for (Place p : itinerary) {
            System.out.println("- " + p);
        }
    }

    private static void printMenu() {
        System.out.println("Available actions:");
        System.out.println("(F)orward");
        System.out.println("(B)ackward");
        System.out.println("(L)ist Places");
        System.out.println("(M)enu");
        System.out.println("(Q)uit");
    }
}
