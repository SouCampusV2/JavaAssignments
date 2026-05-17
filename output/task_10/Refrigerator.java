public class Refrigerator {
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public boolean isHasWorkToDo() {
        return hasWorkToDo;
    }

    public void orderFood() {
        System.out.println("Debug fridge: hasWorkToDo=" + hasWorkToDo);
        if (hasWorkToDo) {
            System.out.println("Refrigerator: Ordering food...");
            hasWorkToDo = false;
        } else {
            System.out.println("Refrigerator: Nothing to do.");
        }
    }
}

