package HumanAnatomy;

public class Lungs extends Organ implements Receivable<Air> {
    Blood blood;
    Air air;

    Lungs(Blood blood, Air air) {
        this.blood = blood;
        this.air = air;
    }

    @Override
    public void receive(Air air) {
        this.air = air;
        System.out.println("Lungs has received air.");
    }

    public double receiveOxygen() {
        System.out.println("Transferring oxygen to lungs");

        double oxygenLevel = blood.getOxygenLevel();

        double updatedOxygenContent = oxygenLevel + (0.3 * air.oxygenContent);

        blood.setOxygenLevel(updatedOxygenContent);

        return updatedOxygenContent;
    }

}
