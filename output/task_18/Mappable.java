public interface Mappable {
    void render();

    static double[] stringToLatLon(String location) {
        String[] parts = location.split(",");
        double lat = Double.parseDouble(parts[0].trim());
        double lon = Double.parseDouble(parts[1].trim());
        return new double[]{lat, lon};
    }
}

