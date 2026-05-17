public class Carpet {
    private double width;
    private double length;

    public static double squareMeterCost = 0.0;

    public Carpet(double width, double length) {
        if (width < 0) width = 0;
        if (length < 0) length = 0;
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public double getLength() {
        return length;
    }

    public double getArea() {
        return width * length;
    }

    public double getTotalCost() {
        double area = getArea();
        double cost = area * squareMeterCost;
        System.out.println("Debug carpet: area=" + area + ", costPerM2=" + squareMeterCost + ", total=" + cost);
        return cost;
    }
}

