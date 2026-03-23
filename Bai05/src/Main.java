import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n = Integer.parseInt(scanner.nextLine().trim());
        Employee[] employees = new Employee[n];
        
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine().trim();
            String[] parts = line.split(" ");
            String type = parts[0];
            
            if (type.equals("F")) {
               
                String name = "";
                for (int j = 1; j < parts.length - 3; j++) {
                    name += parts[j] + " ";
                }
                name = name.trim(); 
                
                double baseSalary = Double.parseDouble(parts[parts.length - 3]); //ko phu thuoc vao do dai cua ten
                double bonus = Double.parseDouble(parts[parts.length - 2]);
                double penalty = Double.parseDouble(parts[parts.length - 1]);
                
                employees[i] = new FullTimeEmployee(name, baseSalary, bonus, penalty);
                
            } else if (type.equals("P")) {
                
                String name = "";
                for (int j = 1; j < parts.length - 2; j++) {
                    name += parts[j] + " ";
                }
                name = name.trim();
                
                int workingHours = Integer.parseInt(parts[parts.length - 2]);
                double hourlyRate = Double.parseDouble(parts[parts.length - 1]);
                
                employees[i] = new PartTimeEmployee(name, workingHours, hourlyRate);
            }
        }
        
        for (Employee emp : employees) {
            System.out.println(emp.getName() + " - " + emp.getEmployeeType() + " - " + emp.calculateSalary());
        }
        
        scanner.close();
    }
}