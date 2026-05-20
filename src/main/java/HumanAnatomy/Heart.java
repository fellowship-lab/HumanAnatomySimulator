package HumanAnatomy;

public class Heart extends Organ implements Pumpable, Receivable<Blood>{
    Blood blood;

    Heart(Blood blood) {
        this.blood = blood;
    }

    @Override
    public void receive(Blood blood) {
        this.blood=blood;
        System.out.println("Heart has received blood...");
        try {
            // Pauses execution for 2 seconds
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // Handle the exception if the sleep is interrupted
            Thread.currentThread().interrupt();
        }

    }

    @Override
    public void pumpBlood() {
        System.out.println("Heart is pumping blood to all the parts of the body.");
        System.out.println("Circulating blood.");
        System.out.println("Waste Level:" + blood.getWasteLevel());
        System.out.println("Oxygen Level:" + blood.getOxygenLevel());
        System.out.println("Nutrient Level:" + blood.getNutrientLevel());
    }
}
