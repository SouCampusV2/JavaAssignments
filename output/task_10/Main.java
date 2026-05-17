public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 10: Challenge 10 (Composition) ===");
        System.out.println();

        SmartKitchen kitchen = new SmartKitchen();

        System.out.println("Demo A) Direct access via getters (appliances called directly)");
        kitchen.addWater();
        kitchen.pourMilk();
        kitchen.loadDishwasher();

        // 1) доступ через геттеры + вызов методов приборов
        kitchen.getCoffeeMaker().brewCoffee();
        kitchen.getRefrigerator().orderFood();
        kitchen.getDishWasher().doDishes();

        System.out.println();
        System.out.println("Demo B) Delegation via doKitchenWork()");

        // 2) второй способ: не трогаем приборы напрямую
        kitchen.setKitchenState(true, false, true);
        kitchen.doKitchenWork();

        System.out.println();
        System.out.println("Demo C) Nothing to do");
        kitchen.doKitchenWork();

        System.out.println();
        System.out.println("=== End ===");
    }
}
