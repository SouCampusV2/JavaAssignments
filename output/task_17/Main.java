import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 17: Challenge 17 (Interfaces) ===");
        System.out.println();

        ArrayList<Mappable> mappables = new ArrayList<>();
        mappables.add(new Building("Tallinna Raekoda", UsageType.GOVERNMENT));
        mappables.add(new Building("Sakala keskus", UsageType.ENTERTAINMENT));
        mappables.add(new Building("Kalevi Keskstaadion", UsageType.SPORTS));
        mappables.add(new UtilityLine("Tallinna Teletorn", UtilityType.FIBER_OPTIC));
        mappables.add(new UtilityLine("Ulemiste jarv", UtilityType.WATER));

        for (Mappable m : mappables) {
            Mappable.mapIt(m);
        }

        System.out.println();
        System.out.println("=== End ===");
    }
}

interface Mappable {
    String JSON_PROPERTY = "\"properties\": { %s }";

    String getLabel();

    Geometry getShape();

    String getMarker();

    String getAdditionalProperties();

    default String toJSON() {
        String base = "\"type\": \"" + getShape() + "\", " +
                "\"label\": \"" + getLabel() + "\", " +
                "\"marker\": \"" + getMarker() + "\"";
        String extra = getAdditionalProperties();
        if (extra != null && extra.length() > 0) {
            return String.format(JSON_PROPERTY, base + ", " + extra);
        }
        return String.format(JSON_PROPERTY, base);
    }

    static void mapIt(Mappable mappable) {
        System.out.println(mappable.toJSON());
    }
}

enum Geometry {
    POINT, LINE, POLYGON
}

enum Color {
    RED, GREEN, BLUE, ORANGE
}

enum PointMarker {
    STAR, TRIANGLE, PUSH_PIN
}

enum LineMarker {
    SOLID, DOTTED, DASHED
}

enum UsageType {
    GOVERNMENT, ENTERTAINMENT, SPORTS
}

enum UtilityType {
    FIBER_OPTIC, WATER, GAS, ELECTRIC
}

class Building implements Mappable {
    private String name;
    private UsageType usage;

    public Building(String name, UsageType usage) {
        this.name = name;
        this.usage = usage;
    }

    @Override
    public String getLabel() {
        return name + " (" + usage + ")";
    }

    @Override
    public Geometry getShape() {
        return Geometry.POINT;
    }

    @Override
    public String getMarker() {
        // простая логика маркера по типу здания
        Color color;
        PointMarker marker;
        switch (usage) {
            case GOVERNMENT:
                color = Color.RED;
                marker = PointMarker.STAR;
                break;
            case ENTERTAINMENT:
                color = Color.GREEN;
                marker = PointMarker.TRIANGLE;
                break;
            case SPORTS:
                color = Color.ORANGE;
                marker = PointMarker.PUSH_PIN;
                break;
            default:
                color = Color.BLUE;
                marker = PointMarker.STAR;
                break;
        }
        return color + " " + marker;
    }

    @Override
    public String getAdditionalProperties() {
        return "\"name\": \"" + name + "\", " +
                "\"usage\": \"" + usage + "\"";
    }
}

class UtilityLine implements Mappable {
    private String name;
    private UtilityType utility;

    public UtilityLine(String name, UtilityType utility) {
        this.name = name;
        this.utility = utility;
    }

    @Override
    public String getLabel() {
        return name + " (" + utility + ")";
    }

    @Override
    public Geometry getShape() {
        return Geometry.LINE;
    }

    @Override
    public String getMarker() {
        Color color;
        LineMarker marker;
        switch (utility) {
            case WATER:
                color = Color.BLUE;
                marker = LineMarker.SOLID;
                break;
            case FIBER_OPTIC:
                color = Color.GREEN;
                marker = LineMarker.DOTTED;
                break;
            case GAS:
                color = Color.ORANGE;
                marker = LineMarker.DASHED;
                break;
            case ELECTRIC:
                color = Color.RED;
                marker = LineMarker.SOLID;
                break;
            default:
                color = Color.BLUE;
                marker = LineMarker.SOLID;
                break;
        }
        return color + " " + marker;
    }

    @Override
    public String getAdditionalProperties() {
        return "\"name\": \"" + name + "\", " +
                "\"utility\": \"" + utility + "\"";
    }
}

