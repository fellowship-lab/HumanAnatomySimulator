package HumanAnatomy;

public class Stomach extends Organ implements Consumable, Receivable<Food> {
    Food food;
    Blood blood;

    Stomach(Food food, Blood blood) {
       this.food = food;
        this.blood = blood;
    }

    @Override
    public void receive(Food food) {
        this.food=food;
        System.out.println("Food has been received and your calorie intake is " + food.calories);
    }

    @Override
    public double consume() {
        System.out.println("Consuming the calorie and getting nutrients.");
        return food.calories * 0.3;
    }
}
