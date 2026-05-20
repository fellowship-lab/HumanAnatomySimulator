package HumanAnatomy;

import java.util.List;

public class BodyFactory {
    public static HumanBody createBody(int bodyId, String bodyName){

        Blood blood=new Blood(100, 200, 500);
        Food food = new Food(500);
        Air air=new Air(400);

        HumanBody body=new HumanBody(bodyId, bodyName);

        CirculatorySystem circulatorySystem=new CirculatorySystem(blood);
        RespiratorySystem respiratorySystem=new RespiratorySystem(blood, air);
        DigestiveSystem digestiveSystem=new DigestiveSystem(food, blood);
        ExcretorySystem excretorySystem=new ExcretorySystem(blood);

        body.addSystem(circulatorySystem);
        body.addSystem(respiratorySystem);
        body.addSystem(digestiveSystem);
        body.addSystem(excretorySystem);

        return body;
    }

}
