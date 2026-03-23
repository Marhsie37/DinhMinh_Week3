import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        List<IPayable> payableList = new ArrayList<>();
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i ++){
            String line = scanner.nextLine();
            String[] parts = line.split(" ");

            String type = parts[0];
            switch (type){
                case "S":
                    String id = parts[1];
                    String name = parts[2];
                    int workingHours = Integer.parseInt(parts[3]);
                    double hourlyRate = Double.parseDouble(parts[4]);
                    PartTimeStaff staff = new PartTimeStaff(id, name, workingHours, hourlyRate);
                    payableList.add(staff);
                    break;
                case "I":
                    String itemName = parts[1];
                    int quantity = Integer.parseInt(parts[2]);
                    double pricePerItem = Double.parseDouble(parts[3]);

                    Invoice invoice = new Invoice(itemName, quantity, pricePerItem);
                    
                    payableList.add(invoice);
                    break;
            }
        }
        double totalPayment = 0;
        System.out.println("Detailed Payment");
        for (IPayable payable : payableList){
            double amount = payable.getPaymentAmount();
            totalPayment += amount;

            if (payable instanceof PartTimeStaff){
                PartTimeStaff staff = (PartTimeStaff) payable;
                System.out.println("PartTimeStaff " + staff.getName() + " - Payment: " + amount);
            }
            else if (payable instanceof Invoice){
                Invoice item = (Invoice) payable;
                System.out.println("Invoice " + item.getItemName() +  " - Payment: " + amount);
            }
        }
        System.out.println("Total Payment = " + totalPayment);
        scanner.close();

    }
}
