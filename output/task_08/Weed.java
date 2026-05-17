public class Weed extends Stone {
    private boolean alive;
    private int size;

    public Weed(int x, int y) {
        super(x, y);
        this.alive = true;
        this.size = 1;
    }

    public boolean isAlive() {
        return alive;
    }

    public void grow() {
        if (!alive) {
            System.out.println("Debug weed: can't grow, it's dead at (" + getX() + "," + getY() + ")");
            return;
        }
        size++;
        System.out.println("Debug weed: grew at (" + getX() + "," + getY() + "), size=" + size);
    }

    public void die() {
        alive = false;
        System.out.println("Debug weed: died at (" + getX() + "," + getY() + ")");
    }

    @Override
    public String toString() {
        return "Weed(" + getX() + "," + getY() + "), alive=" + alive + ", size=" + size;
    }
}

