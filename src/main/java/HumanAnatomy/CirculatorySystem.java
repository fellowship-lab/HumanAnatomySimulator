package HumanAnatomy;

public class CirculatorySystem extends HumanSystem{
    Blood blood;
    private final Heart heart;

    CirculatorySystem(Blood blood){
//        this.heart=heart;
        this.blood=blood;
        heart=new Heart(blood);
    }

    @Override
    public void performFunction() {
        heart.receive(blood);
        System.out.println("Circulatory system ensures blood is received all over the body.");
        heart.pumpBlood();
    }
}
