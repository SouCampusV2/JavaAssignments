public class CoffeeMaker {
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public boolean isHasWorkToDo() {
        return hasWorkToDo;
    }

    public void brewCoffee() {
        System.out.println("Debug coffeeMaker: hasWorkToDo=" + hasWorkToDo);
        if (hasWorkToDo) {
            System.out.println("CoffeeMaker: Brewing coffee...");
            hasWorkToDo = false;
        } else {
            System.out.println("CoffeeMaker: Nothing to do.");
        }
    }
}

