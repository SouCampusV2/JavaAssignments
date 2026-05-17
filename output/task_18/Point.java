import java.util.Arrays;

public abstract class Point implements Mappable {
    private double[] location;

    public Point(String location) {
        this.location = Mappable.stringToLatLon(location);
    }

    public double[] getLocation() {
        return location;
    }

    protected String locationToString() {
        return Arrays.toString(location);
    }
}

