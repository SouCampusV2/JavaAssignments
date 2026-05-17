public class BusStop {
    private String id;
    private String name;
    private double latitude;
    private double longitude;
    private String area;

    public BusStop(String id, String name, double latitude, double longitude, String area) {
        this.id = id;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.area = area;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getArea() {
        return area;
    }

    // Haversine distance in km
    public static double getDistance(BusStop a, BusStop b) {
        double R = 6371.0; // Earth radius in km
        double lat1 = Math.toRadians(a.latitude);
        double lat2 = Math.toRadians(b.latitude);
        double dLat = Math.toRadians(b.latitude - a.latitude);
        double dLon = Math.toRadians(b.longitude - a.longitude);

        double sin1 = Math.sin(dLat / 2.0);
        double sin2 = Math.sin(dLon / 2.0);

        double aa = sin1 * sin1 + Math.cos(lat1) * Math.cos(lat2) * sin2 * sin2;
        double c = 2.0 * Math.atan2(Math.sqrt(aa), Math.sqrt(1.0 - aa));

        double dist = R * c;
        System.out.println("Debug haversine: aa=" + aa + ", c=" + c + ", distKm=" + dist);
        return dist;
    }

    public static boolean isSameArea(BusStop a, BusStop b) {
        if (a.area == null || b.area == null) return false;
        return a.area.trim().equalsIgnoreCase(b.area.trim());
    }
}

