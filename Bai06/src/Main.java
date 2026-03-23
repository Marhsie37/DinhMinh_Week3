import java.time.LocalDate;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Order order = new Order();
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            
            String type = parts[0];
            String code = "P" + (i + 1); 
            String name = parts[1].replace("\"", "");
            double price = Double.parseDouble(parts[2]);

            if (type.equals("E")){
                double warrantyFee = Double.parseDouble(parts[3]);
                Electronics e = new Electronics(code, name , price, warrantyFee);
                order.addProduct(e);

            }
            else if (type.equals("F")){
                LocalDate expiryDate = LocalDate.parse(parts[3]);
                Food f = new Food(code, name, price, expiryDate);
                order.addProduct(f);
            }
        }
        order.printOrder();
        scanner.close();
    }
}
