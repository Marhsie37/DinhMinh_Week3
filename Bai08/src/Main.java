import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        List<Robot> robots = new ArrayList<>();
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0 ; i < n; i++){
            String line = scanner.nextLine();
            String[] parts = line.split(" ");

            String type = parts[0];
            int id = Integer.parseInt(parts[1]);
            String modelName = parts[2];

            switch (type){
                case "DR":
                    robots.add(new DroneRobot(id,modelName));
                    break;
                case "FR":
                    robots.add(new FishRobot(id,modelName));
                    break;
                case "AR":
                    robots.add(new AmphibiousRobot(id,modelName));
                    break;
            }
        }
    
        System.out.println("Performing main task");
        for (Robot robot: robots){
            if (robot instanceof Flyable){ //kiem tra xem doi tuong co phai 1 the hien cua interface, class ko
                ((Flyable) robot).fly();
            }
            if (robot instanceof Swimmable){
                ((Swimmable) robot).swim();
            }
            if (robot instanceof GPS) {
                ((GPS) robot).getCoordinates();
            }
            System.out.println();
        }
        System.out.println("Test DownCasting");
        Robot firstRobot = robots.get(0);
        System.out.println("Robot dau tien: " + firstRobot.getModelName());
        if (firstRobot instanceof Flyable) {
            System.out.println("Robot này có thể bay:");
            Flyable flyingRobot = (Flyable) firstRobot;
            flyingRobot.fly();
        }
        if (robots.size() > 1) {
            Robot secondRobot = robots.get(1);
            System.out.println("Robot thu hai: " + secondRobot.getModelName());
            
            if (secondRobot instanceof Swimmable) {
                System.out.println("Robot này có thể bơi:");
                Swimmable swimmingRobot = (Swimmable) secondRobot;
                swimmingRobot.swim(); 
            }
        }
        scanner.close();
    }
}
