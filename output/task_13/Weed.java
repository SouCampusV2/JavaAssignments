public class Weed extends CellObject {
    private int size = 1;

    public void grow() {
        size++;
    }

    public Weed copy() {
        Weed w = new Weed();
        w.size = this.size;
        return w;
    }
}

