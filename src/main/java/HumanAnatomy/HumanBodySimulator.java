package HumanAnatomy;

public class HumanBodySimulator {
    public static void main(String[] args) {
        HumanBody body1=BodyFactory.createBody(1, "Body1");

        SimulationController controller=new SimulationController();

//        humanBody.simulate();
        controller.start(body1);
    }
}
