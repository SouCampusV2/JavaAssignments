import java.util.Arrays;

public abstract class Line implements Mappable {
    private double[][] locations;

    public Line(String... locationsText) {
        this.locations = new double[locationsText.length][];
        for (int i = 0; i < locationsText.length; i++) {
            this.locations[i] = Mappable.stringToLatLon(locationsText[i]);
        }
    }

    public double[][] getLocations() {
        return locations;
    }

    protected String locationsToString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < locations.length; i++) {
            sb.append(Arrays.toString(locations[i]));
            if (i < locations.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}

