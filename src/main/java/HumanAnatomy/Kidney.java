package HumanAnatomy;

public class Kidney extends Organ implements WasteFilter, Receivable<Blood>{
    Blood blood;

    Kidney(Blood blood) {
        this.blood = blood;
    }

    @Override
    public void receive(Blood blood) {
        System.out.println("Kidney has received the blood...");
    }

    @Override
    public void filterWaste() {
        double wasteLevel = blood.getWasteLevel();
        blood.setWasteLevel(wasteLevel - 0.1 * wasteLevel);
        System.out.println("Waste level after filtering: " + blood.getWasteLevel());
    }
}
