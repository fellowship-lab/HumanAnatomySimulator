package HumanAnatomy;

import java.util.ArrayList;
import java.util.List;

public class HumanBody {

    int bodyId;
    String bodyName;

    List<HumanSystem> humanSystems=new ArrayList<>();
    Blood blood;
    Food food;
    Air air;

//    DigestiveSystem digestiveSystem;
//    CirculatorySystem circulatorySystem;
//    ExcretorySystem excretorySystem;
//    RespiratorySystem respiratorySystem;




    HumanBody(int bodyId, String bodyName){

//        blood = new Blood(100, 200, 500);
//        food = new Food(500);
//        air=new Air(400);

//        digestiveSystem=new DigestiveSystem(food, blood);
//        circulatorySystem=new CirculatorySystem(blood);
//        excretorySystem=new ExcretorySystem(blood);
//        respiratorySystem=new RespiratorySystem(blood, air);


//        humanSystems.add(digestiveSystem);
//        humanSystems.add(circulatorySystem);
//        humanSystems.add(excretorySystem);
//        humanSystems.add(respiratorySystem);

        this.bodyId=bodyId;
        this.bodyName=bodyName;


    }

    public void addSystem(HumanSystem system){
        humanSystems.add(system);
    }

    public void simulateWholeBody(){
        for (HumanSystem system:humanSystems){
            system.performFunction();
        }
    }

    public List<HumanSystem> getHumanSystems() {
        return humanSystems;
    }
}
