public class Fish extends Weed {
    private int x;
    private int y;

    public Fish(int x, int y) {
        super(x, y);
        this.x = x;
        this.y = y;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    public void moveTo(int newX, int newY) {
        System.out.println("Debug fish move: (" + x + "," + y + ") -> (" + newX + "," + newY + ")");
        this.x = newX;
        this.y = newY;
    }

    @Override
    public String toString() {
        return "Fish(" + x + "," + y + "), alive=" + isAlive();
    }
}

