import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();
        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++){
            String line = scanner.nextLine();
            String[] parts = line.split(" ");

            String type = parts[0];
            String name = parts[1];
            double baseSalary = Double.parseDouble(parts[2]);

            switch (type){
                case "E":
                    employees.add(new Employee(name,baseSalary));
                    break;
                case "D":
                    int overtimeHours = Integer.parseInt(parts[3]);
                    employees.add(new Developer(name,baseSalary,overtimeHours));
                    break;
                case "T":
                    int bugsFound = Integer.parseInt(parts[3]);
                    employees.add(new Tester(name,baseSalary,bugsFound));
                    break;

            }
        }
        for (Employee emp : employees){
            double bonus = emp.calculateBonus();
            System.out.println(emp.getName() + " - Bonus: " + bonus);

            if (emp instanceof Developer){
                System.out.println("Tang khoa hoc AWS");

            }
            else if (emp instanceof Tester){
                System.out.println("Tang tool Test");
            }
        }
        scanner.close();
    }
}