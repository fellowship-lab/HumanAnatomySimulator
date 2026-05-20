package HumanAnatomy;

public class ExcretorySystem extends HumanSystem {
    Blood blood;
    private final Kidney kidney;

//    ExcretorySystem(Kidney kidney, Blood blood) {
//        this.kidney = kidney;
//        this.blood= blood;
//    }

    ExcretorySystem(Blood blood) {
//        this.kidney = kidney;
        kidney=new Kidney(blood);
//        this.blood= blood;
    }

    @Override
    public void performFunction() {
        kidney.receive(blood);
        System.out.println("Excretory system filters the blood.");
        kidney.filterWaste();
    }
}
