package HumanAnatomy;


public class DigestiveSystem extends HumanSystem{
   private final Stomach stomach;
   Food food;
   Blood blood;

   DigestiveSystem( Food food, Blood blood){
//       this.stomach=stomach;
       this.food=food;
       this.blood= blood;
       stomach=new Stomach(food, blood);
       organs.add(stomach);
   }

    @Override
    public void performFunction() {
        stomach.receive(food);
        double nutrients= stomach.consume();
        double updatedNutrientLevel=nutrients+blood.nutrientLevel;
        blood.setNutrientLevel(updatedNutrientLevel);
        System.out.println("Stomach is consuming food.");
        System.out.println("Updated nutrient level:" + blood.getNutrientLevel());
    }
}
