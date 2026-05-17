public class DishWasher {
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public boolean isHasWorkToDo() {
        return hasWorkToDo;
    }

    public void doDishes() {
        System.out.println("Debug dishwasher: hasWorkToDo=" + hasWorkToDo);
        if (hasWorkToDo) {
            System.out.println("DishWasher: Washing dishes...");
            hasWorkToDo = false;
        } else {
            System.out.println("DishWasher: Nothing to do.");
        }
    }
}

