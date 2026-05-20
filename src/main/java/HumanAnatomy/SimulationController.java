package HumanAnatomy;

import java.util.List;
import java.util.Scanner;

public class SimulationController {
    private Scanner scanner = new Scanner(System.in);

    public void start(HumanBody body) {
        while (true) {
            System.out.println("\n==== SIMULATION MENU ====");
            System.out.println("1. Simulate Whole Body");
            System.out.println("2. Simulate Specific System");
            System.out.println("3. Exit");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    body.simulateWholeBody();
                    break;

                case 2:
                    simulateSpecificSystem(body);
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid option.");
            }


        }


    }

    private void simulateSpecificSystem(HumanBody body) {
        List<HumanSystem> systems = body.getHumanSystems();

        System.out.println("\n==== SYSTEM SIMULATION MENU ====");
        System.out.println("1. Circulatory System");
        System.out.println("2. Respiratory System");
        System.out.println("3. Digestive System");
        System.out.println("4. Excretory System");

//        for (int i = 1; i <= systems.size(); i++) {
//            System.out.println(i + "." + systems.get(i - 1).getSystemName());
//        }

        int option = scanner.nextInt();

        systems.get(option-1).performFunction();
    }
}
