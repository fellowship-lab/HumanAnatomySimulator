package HumanAnatomy;

public class RespiratorySystem extends HumanSystem{
    Blood blood;
    Air air;
    private final Lungs lungs;

    RespiratorySystem(Blood blood, Air air){
        this.air=air;
        this.blood=blood;
        lungs=new Lungs(blood, air);
    }

    @Override
    public void performFunction() {
        lungs.receive(air);
        System.out.println("Filtering oxygen from air");
        System.out.println("Updated oxygen level: "+lungs.receiveOxygen());
    }
}
