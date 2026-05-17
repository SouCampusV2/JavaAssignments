public class Fish extends Weed {
    private int hunger = 0;
    private static final int STARVE_LIMIT = 4;

    public void increaseHunger() {
        hunger++;
    }

    public void resetHunger() {
        hunger = 0;
    }

    public boolean isStarved() {
        return hunger >= STARVE_LIMIT;
    }

    public Fish copy() {
        Fish f = new Fish();
        f.hunger = this.hunger;
        return f;
    }
}

